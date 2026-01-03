package com.example.cpu_scheduling_simulator.model;

import java.util.List;

public class SimulationRequest {
    private String algorithm;
    private int quantum;
    private List<ProcessDTO> processes;

    public String getAlgorithm() { return algorithm; }
    public void setAlgorithm(String algorithm) { this.algorithm = algorithm; }

    public int getQuantum() { return quantum; }
    public void setQuantum(int quantum) { this.quantum = quantum; }

    public List<ProcessDTO> getProcesses() { return processes; }
    public void setProcesses(List<ProcessDTO> processes) { this.processes = processes; }
}
