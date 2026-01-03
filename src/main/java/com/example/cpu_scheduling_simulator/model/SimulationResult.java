package com.example.cpu_scheduling_simulator.model;

import java.util.List;
import java.util.Map;

public class SimulationResult {
    private List<TimelineSlot> timeline;
    private Map<String, Integer> finishTimes;

    public List<TimelineSlot> getTimeline() { return timeline; }
    public void setTimeline(List<TimelineSlot> timeline) { this.timeline = timeline; }

    public Map<String, Integer> getFinishTimes() { return finishTimes; }
    public void setFinishTimes(Map<String, Integer> finishTimes) {
        this.finishTimes = finishTimes;
    }
}
