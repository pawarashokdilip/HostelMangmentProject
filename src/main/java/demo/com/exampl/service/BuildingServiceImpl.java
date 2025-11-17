package demo.com.exampl.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import demo.com.exampl.entity.Building;
import demo.com.exampl.repository.BuildingRepository;

@Service
public class BuildingServiceImpl implements BuildingService {

	private final BuildingRepository buildingRepository;

	public BuildingServiceImpl(BuildingRepository buildingRepository) {
		this.buildingRepository = buildingRepository;
	}

	@Override
	public Building saveBuilding(Building building) {
		return buildingRepository.save(building);
	}

	@Override
	public List<Building> getAllBuildings() {
		return buildingRepository.findAll();
	}

	@Override
	public Optional<Building> getBuildingById(int id) {
		return buildingRepository.findById(id);
	}

	@Override
	public Building updateBuilding(int id, Building building) {
		building.setId(id);
		return buildingRepository.save(building);
	}

	@Override
	public void deleteBuilding(int id) {
		buildingRepository.deleteById(id);
	}
}
