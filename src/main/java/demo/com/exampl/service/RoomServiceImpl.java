package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import demo.com.exampl.entity.Room;
import demo.com.exampl.repository.RoomRepository;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @Override
    public Optional<Room> getRoomById(int id) {
        return roomRepository.findById(id);
    }

    

    @Override
    public void deleteRoom(int id) {
        roomRepository.deleteById(id);
    }
}
