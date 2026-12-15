package com.bloodbridge.controller;

import com.bloodbridge.model.Donor;
import com.bloodbridge.repository.DonorRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/donors")
public class DonorController {
    private final DonorRepository repository;
    public DonorController(DonorRepository repository){this.repository=repository;}

    @GetMapping public List<Donor> all(){return repository.findAll();}
    @GetMapping("/search") public List<Donor> search(@RequestParam(required=false) String bloodGroup, @RequestParam(required=false, defaultValue="") String city){
        if (bloodGroup != null && !bloodGroup.isBlank()) return repository.findByAvailableTrueAndBloodGroupIgnoreCaseAndCityContainingIgnoreCase(bloodGroup, city);
        return repository.findByAvailableTrueAndCityContainingIgnoreCase(city);
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Donor create(@Valid @RequestBody Donor donor){
        if(repository.existsByEmailIgnoreCase(donor.getEmail())) throw new ResponseStatusException(HttpStatus.CONFLICT,"An account with this email already exists.");
        donor.setId(null); return repository.save(donor);
    }
    @PatchMapping("/{id}/availability") public Donor availability(@PathVariable Long id, @RequestParam boolean available){
        Donor donor=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Donor not found"));
        donor.setAvailable(available); return repository.save(donor);
    }
}
