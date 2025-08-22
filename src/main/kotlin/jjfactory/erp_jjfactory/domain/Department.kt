package jjfactory.erp_jjfactory.domain

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "department")
class Department(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, unique = true, length = 100)
    val name: String,
    val createdAt: LocalDateTime = LocalDateTime.now()
)

