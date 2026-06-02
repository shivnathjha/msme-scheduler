package com.scoreme.scheduler.service;

import com.scoreme.scheduler.model.Instance;
import com.scoreme.scheduler.model.ScheduleResult;

import java.util.*;

public class SchedulerService {
    public ScheduleResult schedule(Instance instance) {
        long startTime = System.currentTimeMillis();
        ScheduleResult result = new ScheduleResult();
        Map<String, Integer> assignment = new LinkedHashMap<>();
        int nTasks = instance.getTasks().size();
        int K = instance.getK();

        // Conflict map
        Map<Integer, Set<Integer>> conflictMap = new HashMap<>();
        for (int i = 0; i < nTasks; i++) conflictMap.put(i, new HashSet<>());
        for (List<Integer> pair : instance.getConflicts()) {
            conflictMap.get(pair.get(0)).add(pair.get(1));
            conflictMap.get(pair.get(1)).add(pair.get(0));
        }

        // Task order: more conflicts, then higher weight
        List<Integer> taskOrder = new ArrayList<>();
        for (int i = 0; i < nTasks; i++) taskOrder.add(i);
        taskOrder.sort((a, b) -> {
            int cmp = Integer.compare(conflictMap.get(b).size(), conflictMap.get(a).size());
            if (cmp != 0) return cmp;
            return Double.compare(instance.getWeights().get(b), instance.getWeights().get(a));
        });

        // Slot usage
        double[][] slotUsage = new double[K][4];

        for (int taskIdx : taskOrder) {
            boolean assigned = false;
            List<Integer> window = instance.getWindows().get(taskIdx);
            int startSlot = window.get(0);
            int endSlot = window.get(1);

            for (int slot = startSlot; slot <= endSlot; slot++) {
                if (isConflict(taskIdx, slot, assignment, conflictMap)) continue;
                if (!hasCapacity(taskIdx, slot, slotUsage, instance)) continue;

                assignment.put(instance.getTasks().get(taskIdx), slot);
                List<Double> res = instance.getResources().get(taskIdx);
                for (int r = 0; r < 4; r++) slotUsage[slot][r] += res.get(r);
                assigned = true;
                break;
            }

            if (!assigned) {
                result.setFeasible(false);
                result.setViolation_reason("No feasible slot for task: " + instance.getTasks().get(taskIdx));
                result.setAssignment(assignment);
                result.setPenalty(-1);
                result.setRuntime_ms(System.currentTimeMillis() - startTime);
                return result;
            }
        }

        double totalPenalty = computePenalty(assignment, instance, slotUsage);

        result.setAssignment(assignment);
        result.setPenalty(totalPenalty);
        result.setFeasible(true);
        result.setViolation_reason("");
        result.setRuntime_ms(System.currentTimeMillis() - startTime);
        return result;
    }

    private boolean isConflict(int taskIdx, int slot, Map<String, Integer> assignment,
                               Map<Integer, Set<Integer>> conflictMap) {
        for (int other : conflictMap.get(taskIdx)) {
            Integer assignedSlot = assignment.get("T" + other);
            if (assignedSlot != null && assignedSlot == slot) return true;
        }
        return false;
    }

    private boolean hasCapacity(int taskIdx, int slot, double[][] slotUsage, Instance instance) {
        List<Double> res = instance.getResources().get(taskIdx);
        List<Double> cap = instance.getCapacities().get(slot);
        for (int r = 0; r < 4; r++)
            if (slotUsage[slot][r] + res.get(r) > cap.get(r)) return false;
        return true;
    }

    private double computePenalty(Map<String, Integer> assignment, Instance instance, double[][] slotUsage) {
        double penalty = 0.0;
        for (int i = 0; i < instance.getTasks().size(); i++) {
            String taskId = instance.getTasks().get(i);
            int slot = assignment.get(taskId);
            penalty += instance.getWeights().get(i) * (slot + 1);
        }
        int K = instance.getK();
        for (int slot = 0; slot < K; slot++) {
            List<Double> cap = instance.getCapacities().get(slot);
            for (int r = 0; r < 4; r++)
                penalty += 0.1 * (cap.get(r) - slotUsage[slot][r]);
        }
        return penalty;
    }
}