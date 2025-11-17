package demo.com.exampl.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import demo.com.exampl.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Integer> {
}
	