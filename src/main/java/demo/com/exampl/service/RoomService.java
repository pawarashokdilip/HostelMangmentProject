package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import demo.com.exampl.entity.Room;

public interface RoomService {
    Room saveRoom(Room room);
    List<Room> getAllRooms();
    Optional<Room> getRoomById(int id);
   
    void deleteRoom(int id);
}
