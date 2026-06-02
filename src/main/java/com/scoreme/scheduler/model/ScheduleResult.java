package com.scoreme.scheduler.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class ScheduleResult {
    private Map<String, Integer> assignment = new LinkedHashMap<>();
    private double penalty;
    private long runtime_ms;
    private boolean feasible;
    private String violation_reason;

    public Map<String, Integer> getAssignment() { return assignment; }
    public void setAssignment(Map<String, Integer> assignment) { this.assignment = assignment; }

    public double getPenalty() { return penalty; }
    public void setPenalty(double penalty) { this.penalty = penalty; }

    public long getRuntime_ms() { return runtime_ms; }
    public void setRuntime_ms(long runtime_ms) { this.runtime_ms = runtime_ms; }

    public boolean isFeasible() { return feasible; }
    public void setFeasible(boolean feasible) { this.feasible = feasible; }

    public String getViolation_reason() { return violation_reason; }
    public void setViolation_reason(String violation_reason) { this.violation_reason = violation_reason; }
}