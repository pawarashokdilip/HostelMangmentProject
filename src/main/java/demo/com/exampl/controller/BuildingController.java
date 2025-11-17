package demo.com.exampl.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import demo.com.exampl.entity.Building;
import demo.com.exampl.service.BuildingService;

@RestController
@RequestMapping("/api/buildings")
public class BuildingController {

    private final BuildingService buildingService;

    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    @PostMapping("/save")
    public Building saveBuilding(@RequestBody Building building) {
        return buildingService.saveBuilding(building);
    }

    @GetMapping("/getAll")
    public List<Building> getAllBuildings() {
        return buildingService.getAllBuildings();
    }

    @GetMapping("/get/{id}")
    public Optional<Building> getBuildingById(@PathVariable int id) {
        return buildingService.getBuildingById(id);
    }

    @PutMapping("/update/{id}")
    public Building updateBuilding(@PathVariable int id, @RequestBody Building building) {
        return buildingService.updateBuilding(id, building);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBuilding(@PathVariable int id) {
        buildingService.deleteBuilding(id);
        return "Building deleted successfully!";
    }
}
