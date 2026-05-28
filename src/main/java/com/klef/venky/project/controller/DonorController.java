package com.klef.venky.project.controller;

import com.klef.venky.project.entity.Donor;
import com.klef.venky.project.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
@CrossOrigin("*")
public class DonorController {

    @Autowired
    private DonorService donorService;

    // Add donor (Admin only)
    @PostMapping("/add")
    public ResponseEntity<Donor> addDonor(@RequestBody Donor donor) {
        return ResponseEntity.ok(donorService.addDonor(donor));
    }

    // Get all donors
    @GetMapping("/all")
    public ResponseEntity<List<Donor>> getAllDonors() {
        return ResponseEntity.ok(donorService.getAllDonors());
    }

    // Get donor by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getDonorById(@PathVariable Long id) {
        return donorService.getDonorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete donor (Admin only)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDonor(@PathVariable Long id) {
        donorService.deleteDonor(id);
        return ResponseEntity.ok("Donor deleted successfully");
    }

    // Search donors by filters
    @GetMapping("/search")
    public ResponseEntity<List<Donor>> searchDonors(
            @RequestParam(required = false) String bloodGroup,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String health) {
        return ResponseEntity.ok(donorService.searchDonors(bloodGroup, location, gender, health));
    }
}
