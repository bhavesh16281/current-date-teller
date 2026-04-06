package com.bhavesh16281.current_date_teller.service;

import com.bhavesh16281.current_date_teller.entity.ApiLogs;
import com.bhavesh16281.current_date_teller.repository.CurrentDateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CurrentDateServiceImpl implements CurrentDateService {

    @Autowired
    private CurrentDateRepository currentDateRepository;

    @Override
    public String addLog() {

        ApiLogs log = new ApiLogs();
        log.setLogMessage("Current date API was called at " + LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        currentDateRepository.save(log);
        return "Success";
    }
}
