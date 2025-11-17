package demo.com.exampl.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import demo.com.exampl.entity.Bed;

public interface BedRepository extends JpaRepository<Bed, Integer> {
}
