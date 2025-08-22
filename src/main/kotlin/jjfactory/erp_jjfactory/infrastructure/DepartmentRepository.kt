package jjfactory.erp_jjfactory.infrastructure

import jjfactory.erp_jjfactory.domain.Department
import org.springframework.data.jpa.repository.JpaRepository

interface DepartmentRepository : JpaRepository<Department, Long> {
}
