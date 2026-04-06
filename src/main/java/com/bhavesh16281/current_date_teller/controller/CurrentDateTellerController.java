package com.bhavesh16281.current_date_teller.controller;

import com.bhavesh16281.current_date_teller.service.CurrentDateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
public class CurrentDateTellerController {

    @Autowired
    private CurrentDateService currentDateService;

    @GetMapping("/getDate")
    public String getCurrentDate() {

        String response = currentDateService.addLog();

        if(response.equals("Success")) {
            return "Successfully logged in table";
        }
        return "Failed to log in table";
    }
}
