package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import demo.com.exampl.entity.Hostel;
import demo.com.exampl.repository.HostelRepository;

@Service
public class HostelServiceImpl implements HostelService {
     @Autowired
     HostelRepository hostelRepository;

    
    @Override
    public Hostel saveHostel(Hostel hostel) {
        return hostelRepository.save(hostel);
    }

    @Override
    public List<Hostel> getAllHostels() {
        return hostelRepository.findAll();
    }

    @Override
    public Optional<Hostel> getHostelById(int id) {
        return hostelRepository.findById(id);
    }

    

    @Override
    public void deleteHostel(int id) {
        hostelRepository.deleteById(id);
    }
}
