package jjfactory.erp_jjfactory.infrastructure

import jjfactory.erp_jjfactory.domain.Permission
import jjfactory.erp_jjfactory.domain.User
import org.springframework.data.jpa.repository.JpaRepository

interface PermissionRepository : JpaRepository<Permission, Long> {
}
