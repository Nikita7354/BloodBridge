package com.bloodbridge.controller;

import com.bloodbridge.model.BloodRequest;
import com.bloodbridge.repository.BloodRequestRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class BloodRequestController {
    private final BloodRequestRepository repository;
    public BloodRequestController(BloodRequestRepository repository){this.repository=repository;}
    @GetMapping public List<BloodRequest> all(){return repository.findAllByOrderByCreatedAtDesc();}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public BloodRequest create(@Valid @RequestBody BloodRequest request){request.setId(null);request.setStatus("OPEN");return repository.save(request);}
    @PatchMapping("/{id}/status") public BloodRequest updateStatus(@PathVariable Long id,@RequestParam String status){
        if(!List.of("OPEN","IN_PROGRESS","FULFILLED","CANCELLED").contains(status)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid status");
        BloodRequest request=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Request not found"));
        request.setStatus(status);return repository.save(request);
    }
}
