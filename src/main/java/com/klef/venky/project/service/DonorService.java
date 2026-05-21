package com.klef.venky.project.service;

import com.klef.venky.project.entity.Donor;

import java.util.List;
import java.util.Optional;

public interface DonorService {
    Donor addDonor(Donor donor);
    List<Donor> getAllDonors();
    Optional<Donor> getDonorById(Long id);
    void deleteDonor(Long id);
    List<Donor> searchDonors(String bloodGroup, String location, String gender, String health);
}
