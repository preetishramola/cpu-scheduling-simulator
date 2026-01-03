package com.example.cpu_scheduling_simulator.service;

import com.example.cpu_scheduling_simulator.model.SimulationRequest;
import com.example.cpu_scheduling_simulator.model.SimulationResult;
import org.springframework.stereotype.Service;

@Service
public class SchedulerService {

    private final FcfsScheduler fcfsScheduler;
    private final RoundRobinScheduler roundRobinScheduler;

    public SchedulerService(FcfsScheduler fcfsScheduler,
                            RoundRobinScheduler roundRobinScheduler) {
        this.fcfsScheduler = fcfsScheduler;
        this.roundRobinScheduler = roundRobinScheduler;
    }

    public SimulationResult simulate(SimulationRequest request) {
        return switch (request.getAlgorithm()) {
            case "FCFS" -> fcfsScheduler.run(request.getProcesses());
            case "RR" -> roundRobinScheduler.run(
                    request.getProcesses(),
                    request.getQuantum()
            );
            default -> throw new IllegalArgumentException("Unsupported algorithm");
        };
    }
}
