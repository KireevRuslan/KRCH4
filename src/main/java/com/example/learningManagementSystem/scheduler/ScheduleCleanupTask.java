package com.example.learningManagementSystem.scheduler;

import com.example.learningManagementSystem.service.ScheduleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduleCleanupTask {

    private static final Logger log =
            LoggerFactory.getLogger(ScheduleCleanupTask.class);

    private final ScheduleService scheduleService;

    public ScheduleCleanupTask(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @Scheduled(cron = "0 0 3 * * *")
    public void cleanup() {
        int deletedCount = scheduleService.deleteOldSchedules();

        log.info("Schedule cleanup completed. Deleted schedules: {}",
                deletedCount);
    }
}