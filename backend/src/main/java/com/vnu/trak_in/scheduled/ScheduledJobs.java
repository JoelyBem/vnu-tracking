package com.vnu.trak_in.scheduled;

import com.vnu.trak_in.leave.usecase.refreshMonthlyLeaves.Handler;
import org.springframework.scheduling.annotation.Scheduled;

public class ScheduledJobs {
    private final Handler allocateMonthlyLeaveHandler;

    public ScheduledJobs(Handler allocateMonthlyLeaveHandler) {
        this.allocateMonthlyLeaveHandler = allocateMonthlyLeaveHandler;
    }

    /**
     * Handler called here only consider that it is run once per month
     * as it is called refreshMonthlyLeaves.
     * If we need to run this command every day (i.e consider day for day update for leaves)
     * then we need to update the handler.
     */
    @Scheduled(cron = "0 0 0 1 * *")
    public void runJobs() {
        this.allocateMonthlyLeaveHandler.handle();
    }
}
