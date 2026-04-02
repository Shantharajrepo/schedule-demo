package com.codesnippet.scheduledemo.controller;

import com.codesnippet.scheduledemo.dto.CronUpdateRequest;
import com.codesnippet.scheduledemo.repository.ScheduleConfigRepository;
import com.codesnippet.scheduledemo.schedulers.DynamicSchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
we can update the cron expression dynamically by calling the below end point without
changing the code  and no restart needed.

with help of ThreadPoolTaskScheduler we are scheduling the task
 */
@RestController
@RequestMapping("/scheduler")
public class SchedulerController {

    @Autowired
    private DynamicSchedulerService dynamicSchedulerService;


    @PostMapping("/update-cron")
    public ResponseEntity<String> updateCron(@RequestBody CronUpdateRequest request) {
        dynamicSchedulerService.updateCronExpression(request.getTaskName(), request.getCronExpression());
        System.out.println("all done");
        return ResponseEntity.ok("Cron expression updated successfully!");
    }

}
