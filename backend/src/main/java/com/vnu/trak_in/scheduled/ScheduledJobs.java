package com.vnu.trak_in.scheduled;

import com.vnu.trak_in.leave.usecase.allocateAutoMonthlyLeave.Handler;
import org.springframework.scheduling.annotation.Scheduled;

public class ScheduledJobs {
    private final Handler allocateMonthlyLeaveHandler;

    public ScheduledJobs(Handler allocateMonthlyLeaveHandler) {
        this.allocateMonthlyLeaveHandler = allocateMonthlyLeaveHandler;
    }

    @Scheduled(cron = "0 0 0 1 * *")
    public void runJobs() {
        this.allocateMonthlyLeaveHandler.handle();
    }
}
