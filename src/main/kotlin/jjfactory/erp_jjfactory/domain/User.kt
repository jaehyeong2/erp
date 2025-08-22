package jjfactory.erp_jjfactory.domain

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "erp_user")
class User(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, unique = true, length = 50)
    val username: String,

    @Column(nullable = false)
    val password: String,  // 해시 저장 (bcrypt, argon2 등)

    @Column(nullable = false, unique = true, length = 100)
    val email: String,

    val createdAt: LocalDateTime = LocalDateTime.now()
)

