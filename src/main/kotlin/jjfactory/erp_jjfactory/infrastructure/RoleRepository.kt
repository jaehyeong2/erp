package jjfactory.erp_jjfactory.infrastructure

import jjfactory.erp_jjfactory.domain.Role
import jjfactory.erp_jjfactory.domain.User
import org.springframework.data.jpa.repository.JpaRepository

interface RoleRepository : JpaRepository<Role, Long> {
}
