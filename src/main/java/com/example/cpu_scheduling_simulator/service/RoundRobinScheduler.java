package com.example.cpu_scheduling_simulator.service;

import com.example.cpu_scheduling_simulator.model.ProcessDTO;
import com.example.cpu_scheduling_simulator.model.SimulationResult;
import com.example.cpu_scheduling_simulator.model.TimelineSlot;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RoundRobinScheduler {

    public SimulationResult run(List<ProcessDTO> processes, int quantum) {
        Queue<ProcessDTO> queue = new LinkedList<>();
        Map<String, Integer> remaining = new HashMap<>();
        Map<String, Integer> finishTimes = new HashMap<>();
        List<TimelineSlot> timeline = new ArrayList<>();

        for (ProcessDTO p : processes) {
            remaining.put(p.getName(), p.getServiceTime());
            queue.offer(p);
        }

        int time = 0;
        while (!queue.isEmpty()) {
            ProcessDTO p = queue.poll();
            int run = Math.min(quantum, remaining.get(p.getName()));

            for (int i = 0; i < run; i++) {
                timeline.add(new TimelineSlot(time++, p.getName()));
            }

            remaining.put(p.getName(), remaining.get(p.getName()) - run);

            if (remaining.get(p.getName()) > 0) {
                queue.offer(p);
            } else {
                finishTimes.put(p.getName(), time);
            }
        }

        SimulationResult result = new SimulationResult();
        result.setTimeline(timeline);
        result.setFinishTimes(finishTimes);
        return result;
    }
}
