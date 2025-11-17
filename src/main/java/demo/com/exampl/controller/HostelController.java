package demo.com.exampl.controller;


import demo.com.exampl.entity.Hostel;
import demo.com.exampl.service.HostelService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/hostels")
public class HostelController {

    private final HostelService hostelService;

    public HostelController(HostelService hostelService) {
        this.hostelService = hostelService;
    }

    @PostMapping("/save")
    public Hostel saveHostel(@RequestBody Hostel hostel) {
        return hostelService.saveHostel(hostel);
    }

    @GetMapping("/getAll")
    public List<Hostel> getAllHostels() {
        return hostelService.getAllHostels();
    }

    @GetMapping("/get/{id}")
    public Optional<Hostel> getHostelById(@PathVariable int id) {
        return hostelService.getHostelById(id);
    }

   

    @DeleteMapping("/delete/{id}")
    public String deleteHostel(@PathVariable int id) {
        hostelService.deleteHostel(id);
        return "Hostel deleted successfully!";
    }
}
