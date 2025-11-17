package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import demo.com.exampl.entity.Floor;
import demo.com.exampl.repository.FloorRepository;

@Service
public class FloorServiceImpl implements FloorService {

    private final FloorRepository floorRepository;

    public FloorServiceImpl(FloorRepository floorRepository) {
        this.floorRepository = floorRepository;
    }

    @Override
    public Floor saveFloor(Floor floor) {
        return floorRepository.save(floor);
    }

    @Override
    public List<Floor> getAllFloors() {
        return floorRepository.findAll();
    }

    @Override
    public Optional<Floor> getFloorById(int id) {
        return floorRepository.findById(id);
    }

  

    @Override
    public void deleteFloor(int id) {
        floorRepository.deleteById(id);
    }
}

