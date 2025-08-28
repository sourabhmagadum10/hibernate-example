package com.repositery;
import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.EmployeeEntity;

public interface EmployeeRepositery extends JpaRepository<EmployeeEntity, Long> {

}
