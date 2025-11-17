package demo.com.exampl.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import demo.com.exampl.entity.Hostel;

public interface HostelRepository extends JpaRepository<Hostel, Integer> {
}
