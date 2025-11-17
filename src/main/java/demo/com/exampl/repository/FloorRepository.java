package demo.com.exampl.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import demo.com.exampl.entity.Floor;

public interface FloorRepository extends JpaRepository<Floor, Integer> {
}
