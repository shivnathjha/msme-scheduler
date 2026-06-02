package com.scoreme.scheduler.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.scoreme.scheduler.model.Instance;
import com.scoreme.scheduler.model.ScheduleResult;

import java.io.File;
import java.io.IOException;

public class JsonUtil {
    private static final ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    public static Instance readInstance(String filePath) throws IOException {
        return mapper.readValue(new File(filePath), Instance.class);
    }

    public static void writeResult(String filePath, ScheduleResult result) throws IOException {
        mapper.writeValue(new File(filePath), result);
    }
}