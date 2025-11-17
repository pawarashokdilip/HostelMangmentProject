package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import demo.com.exampl.entity.Bed;

public interface BedService {
    Bed saveBed(Bed bed);
    List<Bed> getAllBeds();
    Optional<Bed> getBedById(int id);
    void deleteBed(int id);
}
