package com.example.scope_india.service;

import com.example.scope_india.model.Register;
import com.example.scope_india.repository.RegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceRegister {

    @Autowired
    private RegisterRepository repositoryRegister;

    @Autowired
    private emailService emailService;
    public void saveData(Register reg){
        repositoryRegister.save(reg);
        try {
            emailService.sendRegistrationConfirmation(reg.getEmail(),reg.getName(),reg.getCourse());
        } catch (Exception e) {
            System.out.println("Error sending email: " + e.getMessage());
        }
    }

}
