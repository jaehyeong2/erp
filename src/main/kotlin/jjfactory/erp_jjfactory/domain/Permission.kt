package jjfactory.erp_jjfactory.domain

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "permission")
class Permission(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, unique = true, length = 100)
    val code: String,   // 예: VIEW_ORDER, APPROVE_PAYMENT

    @Column(length = 255)
    val description: String? = null,
    val createdAt: LocalDateTime = LocalDateTime.now()
)

