package jjfactory.erp_jjfactory.domain

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "role")
class Role(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, unique = true, length = 50)
    val name: String,
    val createdAt: LocalDateTime = LocalDateTime.now()
)

