package dev.pdp


import org.springframework.stereotype.Component


@Component
class ExperienceMapper{
    fun fromEntity(entity: Experience): ExperienceResponse{
        entity.run {
            return ExperienceResponse(
                id = id,
                name = name
        )}}
}

@Component
class ScheduleMapper{
    fun fromEntity(entity: Schedule): ScheduleResponse{
        entity.run {
            return ScheduleResponse(
                id = id,
                name = name
            )
        }
    }
}

@Component
class AreaMapper{
    fun fromEntity(entity: Area): AreaResponse{
        entity.run {
            return AreaResponse(
                id = uuid,
                name = name,
                url = url
            )
        }
    }
}

@Component
class SnippetMapper{
    fun fromEntity(entity: Snippet): SnippetResponse{
        entity.run {
            return SnippetResponse(
                requirement = requirement,
                responsibility = responsibility
            )
        }
    }
}

@Component
class AddressMapper{
    fun fromEntity(entity: Address): AddressResponse{
        entity.run {
            return AddressResponse(
                city = city,
                street = street,
                building = building,
                lat = lat,
                lng = lng,
                description = description,
                raw = raw
            )
        }
    }
}

