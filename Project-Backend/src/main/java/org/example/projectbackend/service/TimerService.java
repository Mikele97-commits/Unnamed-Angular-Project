package org.example.projectbackend.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class TimerService {

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    public void leatherCraftTimer(int minutes) {

        scheduler.schedule(() -> {

        }, minutes, TimeUnit.MINUTES);

    }


}