package com.example.cpu_scheduling_simulator.controller;

import com.example.cpu_scheduling_simulator.model.SimulationRequest;
import com.example.cpu_scheduling_simulator.model.SimulationResult;
import com.example.cpu_scheduling_simulator.service.SchedulerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/schedule")
public class SchedulerController {

    private final SchedulerService schedulerService;

    public SchedulerController(SchedulerService schedulerService) {
        this.schedulerService = schedulerService;
    }

    @PostMapping("/simulate")
    public SimulationResult simulate(@RequestBody SimulationRequest request) {
        return schedulerService.simulate(request);
    }
}
