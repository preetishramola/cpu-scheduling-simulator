package com.example.cpu_scheduling_simulator.model;

public class ProcessDTO {
    private String name;
    private int arrivalTime;
    private int serviceTime;
    private int priority;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(int arrivalTime) { this.arrivalTime = arrivalTime; }

    public int getServiceTime() { return serviceTime; }
    public void setServiceTime(int serviceTime) { this.serviceTime = serviceTime; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
}
