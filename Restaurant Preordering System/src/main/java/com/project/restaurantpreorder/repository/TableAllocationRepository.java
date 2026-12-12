package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.model.TableAllocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TableAllocationRepository extends JpaRepository<TableAllocation, Long> {
}
