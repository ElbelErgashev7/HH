package dev.pdp

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api")
class Controller(
    private val addressService: AddressService,
    private val experienceService: ExperienceService,
    private val scheduleService: ScheduleService,
    private val areaService: AreaService
) {

    @GetMapping("/address")
    fun getAllAddresses(): List<AddressResponse> = addressService.getAll()

    @GetMapping("/experience")
    fun getAllExperiences(): List<ExperienceResponse> = experienceService.getAll()

    @GetMapping("/areas")
    fun getAllAreas(): List<AreaResponse> = areaService.getAll()

    @GetMapping("/schedule")
    fun getAllSchedules(): List<ScheduleResponse> = scheduleService.getAll()
}
