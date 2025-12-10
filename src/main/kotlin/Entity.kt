package dev.pdp

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.util.*

@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
open class BaseEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,
    @CreatedDate @Temporal(TemporalType.TIMESTAMP) var createdDate: Date? = null,
    @LastModifiedDate @Temporal(TemporalType.TIMESTAMP) var modifiedDate: Date? = null,
    @CreatedBy var createdBy: Long? = null,
    @LastModifiedBy var lastModifiedBy: Long? = null,
    @Column(nullable = false) @ColumnDefault(value = "false") var deleted: Boolean = false
)

@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
class Experience(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var uuid: Long? = null,
    var id: String,
    var name: String,
)

@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
class Schedule(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var uuid: Long? = null,
    var id: String,
    var name: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
class Area(
    var uuid: Long,
    var name: String,
    var url: String,
) : BaseEntity() {}
@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
class Snippet(
    var requirement: String,
    var responsibility: String,
) : BaseEntity() {}
@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
class Address(
    var city: String,
    var street: String?,
    var building: String?,
    var lat: Double?,
    var lng: Double?,
    var description: String?,
    var raw: String?,
) : BaseEntity() {}
