package dev.pdp

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.stereotype.Component
import kotlinx.coroutines.runBlocking
import org.springframework.stereotype.Service
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse



fun fetchJson(): String {
    val client = HttpClient.newHttpClient()
    val request = HttpRequest.newBuilder()
        .uri(URI.create("https://api.hh.ru/vacancies"))
        .GET()
        .build()
    val response = client.send(request, HttpResponse.BodyHandlers.ofString())
    return response.body()
}


@Component
class AreaFetcher(
    private val scheduleRepository: ScheduleRepository,
    private val snippetRepository: SnippetRepository,
    private val addressRepository: AddressRepository,
    private val experienceRepository: ExperienceRepository,
    private val areaRepository: AreaRepository
) : ApplicationRunner {
    override fun run(args: ApplicationArguments?) {
        runBlocking {
            val mapper = ObjectMapper()
            val root: JsonNode = mapper.readTree(fetchJson())
            val items = root.get("items")
            val experiences = mutableListOf<Experience>()
            val schedules = mutableListOf<Schedule>()
            val areas = mutableListOf<Area>()
            val snippets = mutableListOf<Snippet>()
            val addresses = mutableListOf<Address>()
            for (item in items) {
                item.get("experience")?.takeIf { !it.isNull }?.let { node ->
                    val obj = mapper.treeToValue(node, Experience::class.java)
                    experiences.add(obj)
                }
                item.get("schedule")?.takeIf { !it.isNull }?.let { node ->
                    val obj = mapper.treeToValue(node, Schedule::class.java)
                    schedules.add(obj)
                }
                item.get("area")?.takeIf { !it.isNull }?.let { node ->
                    val obj = mapper.treeToValue(node, Area::class.java)
                    areas.add(obj)
                }
                item.get("address")?.takeIf { !it.isNull }?.let { node ->
                    val obj = mapper.treeToValue(node, Address::class.java)
                    addresses.add(obj)
                }
            }
            areaRepository.saveAll(areas)
            experienceRepository.saveAll(experiences)
            scheduleRepository.saveAll(schedules)
            snippetRepository.saveAll(snippets)
            addressRepository.saveAll(addresses)
        }
    }
}


interface AreaService {
    fun getAll(): List<AreaResponse>
}

@Service
class AreaServiceImpl(
    private val areaRepository: AreaRepository,
    private val areaMapper: AreaMapper
): AreaService {
    override fun getAll(): List<AreaResponse> {
        return areaRepository.findAllNotDeleted().map {
            areaMapper.fromEntity(it)
        }
    }
}



interface AddressService {
    fun getAll(): List<AddressResponse>
}
@Service
class AddressServiceImpl(
    private val addressRepository: AddressRepository,
    private val addressMapper: AddressMapper
): AddressService {
    override fun getAll(): List<AddressResponse> {
      return  addressRepository.findAllNotDeleted().map {
            addressMapper.fromEntity(it)
        }
    }
}

interface ExperienceService {
    fun getAll(): List<ExperienceResponse>
}
@Service
class ExperienceServiceImpl(
    private val experienceRepository: ExperienceRepository,
    private val experienceMapper: ExperienceMapper
): ExperienceService {
    override fun getAll(): List<ExperienceResponse> = experienceRepository.findAll().map {
        experienceMapper.fromEntity(it)
    }

}


interface ScheduleService {
    fun getAll(): List<ScheduleResponse>
}
@Service
class ScheduleServiceImpl(
    private val scheduleRepository: ScheduleRepository,
    private val mapper: ScheduleMapper
): ScheduleService{
    override fun getAll(): List<ScheduleResponse>{
        return scheduleRepository.findAll().map {
        mapper.fromEntity(it)
        }
    }
}






