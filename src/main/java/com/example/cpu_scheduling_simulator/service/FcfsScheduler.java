package com.example.cpu_scheduling_simulator.service;

import com.example.cpu_scheduling_simulator.model.ProcessDTO;
import com.example.cpu_scheduling_simulator.model.SimulationResult;
import com.example.cpu_scheduling_simulator.model.TimelineSlot;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FcfsScheduler {

    public SimulationResult run(List<ProcessDTO> processes) {
        List<TimelineSlot> timeline = new ArrayList<>();
        Map<String, Integer> finishTimes = new HashMap<>();

        int time = 0;
        for (ProcessDTO p : processes) {
            time = Math.max(time, p.getArrivalTime());
            for (int i = 0; i < p.getServiceTime(); i++) {
                timeline.add(new TimelineSlot(time++, p.getName()));
            }
            finishTimes.put(p.getName(), time);
        }

        SimulationResult result = new SimulationResult();
        result.setTimeline(timeline);
        result.setFinishTimes(finishTimes);
        return result;
    }
}
