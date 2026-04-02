package com.codesnippet.scheduledemo.schedulers;

import com.codesnippet.scheduledemo.entity.ScheduleConfig;
import com.codesnippet.scheduledemo.repository.ScheduleConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

import java.util.concurrent.ScheduledFuture;

@Service
public class DynamicSchedulerService {

    @Autowired
    private ScheduleConfigRepository scheduleConfigRepository;
    @Autowired
    private OrderScheduler orderScheduler;
    private final ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
    private ScheduledFuture<?> scheduledTask;

    public DynamicSchedulerService() {
        taskScheduler.initialize();
    }

    public void updateCronExpression(String taskName, String newCron) {
        ScheduleConfig config = scheduleConfigRepository.findByTaskName(taskName)
                .orElse(new ScheduleConfig());
        config.setTaskName(taskName);
        config.setCronExpression(newCron);
        scheduleConfigRepository.save(config);

        System.out.println("cron saved into db and calling method");

        restartScheduledTask(newCron);

        System.out.println("method done");
    }

    private void restartScheduledTask(String cronExpression) {

        System.out.println("method called");
        if (scheduledTask != null) {
            scheduledTask.cancel(false);
        }
        scheduledTask = taskScheduler.schedule(orderScheduler::processPendingOrders,new CronTrigger(cronExpression));

        System.out.println(scheduledTask);

        System.out.println("method finished");
    }

}
