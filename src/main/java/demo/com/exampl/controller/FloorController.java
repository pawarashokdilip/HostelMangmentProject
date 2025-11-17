package demo.com.exampl.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import demo.com.exampl.entity.Floor;
import demo.com.exampl.service.FloorService;

@RestController
@RequestMapping("/api/floors")
public class FloorController {

    private final FloorService floorService;

    public FloorController(FloorService floorService) {
        this.floorService = floorService;
    }

    @PostMapping("/save")
    public Floor saveFloor(@RequestBody Floor floor) {
        return floorService.saveFloor(floor);
    }

    @GetMapping("/getAll")
    public List<Floor> getAllFloors() {
        return floorService.getAllFloors();
    }

    @GetMapping("/get/{id}")
    public Optional<Floor> getFloorById(@PathVariable int id) {
        return floorService.getFloorById(id);
    }

   

    @DeleteMapping("/delete/{id}")
    public String deleteFloor(@PathVariable int id) {
        floorService.deleteFloor(id);
        return "Floor deleted successfully!";
    }
}
