package com.example.demo.service;

import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;

@Component
public class ScheduledTasks {

    private final Logger log = LoggerFactory.getLogger(ScheduledTasks.class);

    @Scheduled(fixedRate = 2000) // every hour at minute 0
    @SchedulerLock(name = "hourlyTask", lockAtMostFor = "10s", lockAtLeastFor = "1s")
    public void hourlyTask() {
        log.info("[ShedLock] hourlyTask executed at {}", ZonedDateTime.now());
    }

    @Scheduled(cron = "0 0 14 * * *") // every day at 14:00 (2pm)
    @SchedulerLock(name = "dailyAt2pmTask", lockAtMostFor = "PT55M", lockAtLeastFor = "PT1M")
    public void dailyAt2pmTask() {
        log.info("[ShedLock] dailyAt2pmTask executed at {}", ZonedDateTime.now());
    }

    @Scheduled(cron = "0 0 0 * * SUN") // every Sunday at midnight
    @SchedulerLock(name = "weeklySundayTask", lockAtMostFor = "PT23H", lockAtLeastFor = "PT1M")
    public void weeklySundayTask() {
        log.info("[ShedLock] weeklySundayTask executed at {}", ZonedDateTime.now());
    }

    @Scheduled(cron = "0 0 0 * * SAT") // every Saturday at midnight
    @SchedulerLock(name = "weeklySaturdayTask", lockAtMostFor = "PT23H", lockAtLeastFor = "PT1M")
    public void weeklySaturdayTask() {
        log.info("[ShedLock] weeklySaturdayTask executed at {}", ZonedDateTime.now());
    }
}
