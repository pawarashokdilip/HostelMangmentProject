package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import demo.com.exampl.entity.Hostel;

public interface HostelService {
    Hostel saveHostel(Hostel hostel);
    List<Hostel> getAllHostels();
    Optional<Hostel> getHostelById(int id);
    
    void deleteHostel(int id);
}
