package com.scoreme.scheduler;

import com.scoreme.scheduler.model.Instance;
import com.scoreme.scheduler.model.ScheduleResult;
import com.scoreme.scheduler.service.SchedulerService;
import com.scoreme.scheduler.util.JsonUtil;

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length < 2) {
                System.out.println("Usage: java Main <input_json> <output_json>");
                return;
            }
            String inputPath = args[0];
            String outputPath = args[1];

            Instance instance = JsonUtil.readInstance(inputPath);
            SchedulerService service = new SchedulerService();
            ScheduleResult result = service.schedule(instance);
            JsonUtil.writeResult(outputPath, result);
            System.out.println("Scheduling completed. Output: " + outputPath);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}