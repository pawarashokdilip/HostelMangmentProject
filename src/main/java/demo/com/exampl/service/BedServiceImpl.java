package demo.com.exampl.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import demo.com.exampl.entity.Bed;
import demo.com.exampl.repository.BedRepository;

@Service
public class BedServiceImpl implements BedService {

    private final BedRepository bedRepository;

    public BedServiceImpl(BedRepository bedRepository) {
        this.bedRepository = bedRepository;
    }

    @Override
    public Bed saveBed(Bed bed) {
        return bedRepository.save(bed);
    }

    @Override
    public List<Bed> getAllBeds() {
        return bedRepository.findAll();
    }

    @Override
    public Optional<Bed> getBedById(int id) {
        return bedRepository.findById(id);
    }

  

    @Override
    public void deleteBed(int id) {
        bedRepository.deleteById(id);
    }
}

