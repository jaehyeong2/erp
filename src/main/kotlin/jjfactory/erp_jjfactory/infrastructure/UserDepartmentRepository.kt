package jjfactory.erp_jjfactory.infrastructure

import jjfactory.erp_jjfactory.domain.UserDepartment
import org.springframework.data.jpa.repository.JpaRepository

interface UserDepartmentRepository : JpaRepository<UserDepartment, Long> {
}
