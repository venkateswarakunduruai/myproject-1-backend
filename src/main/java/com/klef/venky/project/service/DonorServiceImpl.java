package com.klef.venky.project.service;

import com.klef.venky.project.entity.Donor;
import com.klef.venky.project.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class DonorServiceImpl implements DonorService {

    @Autowired
    private DonorRepository donorRepository;

    @Override
    public Donor addDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    @Override
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    @Override
    public Optional<Donor> getDonorById(Long id) {
        return donorRepository.findById(id);
    }

    @Override
    public void deleteDonor(Long id) {
        donorRepository.deleteById(id);
    }

    @Override
    public List<Donor> searchDonors(String bloodGroup, String location, String gender, String health) {
        return donorRepository.findAll().stream()
                .filter(d -> matchesBloodGroup(d, bloodGroup))
                .filter(d -> matchesLocation(d, location))
                .filter(d -> matchesGender(d, gender))
                .filter(d -> matchesHealth(d, health))
                .toList();
    }

    private boolean matchesBloodGroup(Donor d, String bloodGroup) {
        return bloodGroup == null || bloodGroup.isEmpty() || d.getBloodGroup().equalsIgnoreCase(bloodGroup);
    }

    private boolean matchesLocation(Donor d, String location) {
        return location == null || location.isEmpty() || d.getLocation().toLowerCase(Locale.ROOT).contains(location.toLowerCase(Locale.ROOT));
    }

    private boolean matchesGender(Donor d, String gender) {
        return gender == null || gender.isEmpty() || d.getGender().equalsIgnoreCase(gender);
    }

    private boolean matchesHealth(Donor d, String health) {
        return health == null || health.isEmpty() || d.getHealth().equalsIgnoreCase(health);
    }
}
