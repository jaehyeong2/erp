package jjfactory.erp_jjfactory.domain

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "user_department")
class UserDepartment(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    val department: Department,
    val createdAt: LocalDateTime = LocalDateTime.now()
)
