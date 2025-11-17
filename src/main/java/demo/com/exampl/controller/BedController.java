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

import demo.com.exampl.entity.Bed;
import demo.com.exampl.service.BedService;

@RestController
@RequestMapping("/api/beds")
public class BedController {

    private final BedService bedService;

    public BedController(BedService bedService) {
        this.bedService = bedService;
    }

    @PostMapping("/save")
    public Bed saveBed(@RequestBody Bed bed) {
        return bedService.saveBed(bed);
    }

    @GetMapping("/getAll")
    public List<Bed> getAllBeds() {
        return bedService.getAllBeds();
    }

    @GetMapping("/get/{id}")
    public Optional<Bed> getBedById(@PathVariable int id) {
        return bedService.getBedById(id);
    }

   
    @DeleteMapping("/delete/{id}")
    public String deleteBed(@PathVariable int id) {
        bedService.deleteBed(id);
        return "Bed deleted successfully!";
    }
}
