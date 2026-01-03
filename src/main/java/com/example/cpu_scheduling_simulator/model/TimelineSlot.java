package com.example.cpu_scheduling_simulator.model;

public class TimelineSlot {
    private int time;
    private String process;

    // REQUIRED for Jackson
    public TimelineSlot() {
    }

    public TimelineSlot(int time, String process) {
        this.time = time;
        this.process = process;
    }

    public int getTime() { return time; }
    public void setTime(int time) { this.time = time; }

    public String getProcess() { return process; }
    public void setProcess(String process) { this.process = process; }
}
