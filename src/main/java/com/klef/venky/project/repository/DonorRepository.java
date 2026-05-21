package com.klef.venky.project.repository;

import com.klef.venky.project.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long> {

    List<Donor> findByBloodGroup(String bloodGroup);

    List<Donor> findByLocationContainingIgnoreCase(String location);

    List<Donor> findByGender(String gender);

    List<Donor> findByHealth(String health);

    List<Donor> findByBloodGroupAndLocationContainingIgnoreCaseAndGenderAndHealth(
            String bloodGroup, String location, String gender, String health);
}
