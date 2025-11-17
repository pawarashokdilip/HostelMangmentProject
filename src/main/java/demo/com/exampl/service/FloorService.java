package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import demo.com.exampl.entity.Floor;

public interface FloorService {
    Floor saveFloor(Floor floor);
    List<Floor> getAllFloors();
    Optional<Floor> getFloorById(int id);
    
    void deleteFloor(int id);
}

