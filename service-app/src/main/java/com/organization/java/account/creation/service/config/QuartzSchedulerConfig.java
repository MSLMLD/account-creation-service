package com.organization.java.account.creation.service.config;

import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.organization.java.account.creation.service.job.CvlVerificationJob;
import com.organization.java.account.creation.service.job.CdslVerificationJob;
import com.organization.java.account.creation.service.job.ExchangeVerificationJob;

@Configuration
public class QuartzSchedulerConfig {

    @Bean
    public JobDetail cvlVerificationJobDetail() {
        return JobBuilder.newJob(CvlVerificationJob.class)
                .withIdentity("cvlVerificationJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger cvlVerificationJobTrigger() {
        SimpleScheduleBuilder scheduleBuilder = SimpleScheduleBuilder.simpleSchedule()
                .withIntervalInMinutes(5)
                .repeatForever();

        return TriggerBuilder.newTrigger()
                .forJob(cvlVerificationJobDetail())
                .withIdentity("cvlVerificationTrigger")
                .withSchedule(scheduleBuilder)
                .build();
    }

    @Bean
    public JobDetail cdslVerificationJobDetail() {
        return JobBuilder.newJob(CdslVerificationJob.class)
                .withIdentity("cdslVerificationJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger cdslVerificationJobTrigger() {
        SimpleScheduleBuilder scheduleBuilder = SimpleScheduleBuilder.simpleSchedule()
                .withIntervalInMinutes(10)
                .repeatForever();

        return TriggerBuilder.newTrigger()
                .forJob(cdslVerificationJobDetail())
                .withIdentity("cdslVerificationTrigger")
                .withSchedule(scheduleBuilder)
                .build();
    }

    @Bean
    public JobDetail exchangeVerificationJobDetail() {
        return JobBuilder.newJob(ExchangeVerificationJob.class)
                .withIdentity("exchangeVerificationJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger exchangeVerificationJobTrigger() {
        SimpleScheduleBuilder scheduleBuilder = SimpleScheduleBuilder.simpleSchedule()
                .withIntervalInMinutes(2)
                .repeatForever();

        return TriggerBuilder.newTrigger()
                .forJob(exchangeVerificationJobDetail())
                .withIdentity("exchangeVerificationTrigger")
                .withSchedule(scheduleBuilder)
                .build();
    }
}
