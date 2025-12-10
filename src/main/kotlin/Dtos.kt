package dev.pdp
import com.fasterxml.jackson.annotation.JsonSetter
import com.fasterxml.jackson.annotation.Nulls
import com.squareup.moshi.JsonClass

data class BaseMessage(
    val code: Long? = null,
    val message: String? = null
)

@JsonClass(generateAdapter = true)
data class ExperienceResponse(
    var id: String,
    var name: String,
)


@JsonClass(generateAdapter = true)
data class ScheduleResponse(
    var id: String,
    var name: String
)

@JsonClass(generateAdapter = true)
data class AreaResponse(
    var id: Long,
    var name: String,
    var url: String,
)

@JsonClass(generateAdapter = true)
data class SnippetResponse(
    @JsonSetter(nulls = Nulls.AS_EMPTY)
    var requirement: String?,
    var responsibility: String?,
)

@JsonClass(generateAdapter = true)
data class AddressResponse(
    var city: String,
    var street: String?,
    var building: String?,
    var lat: Double?,
    var lng: Double?,
    var description: String?,
    var raw: String?
)
