package com.SpringbootStating.starting.repositories;

import com.SpringbootStating.starting.entities.EmployeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeEntity,Integer> {
}
