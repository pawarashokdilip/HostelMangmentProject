package demo.com.exampl.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import demo.com.exampl.entity.Building;

public interface BuildingRepository extends JpaRepository<Building, Integer> {
}

