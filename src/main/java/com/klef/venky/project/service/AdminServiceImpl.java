package com.klef.venky.project.service;

import com.klef.venky.project.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public boolean login(String username, String password) {
        return adminRepository.findByUsernameAndPassword(username, password).isPresent();
    }
}
