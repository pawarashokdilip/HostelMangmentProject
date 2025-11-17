package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import demo.com.exampl.entity.Building;

public interface BuildingService {
    Building saveBuilding(Building building);
    List<Building> getAllBuildings();
    Optional<Building> getBuildingById(int id);
    Building updateBuilding(int id, Building building);
    void deleteBuilding(int id);
}
