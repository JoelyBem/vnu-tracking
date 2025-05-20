package com.vnu.trak_in.listeners;

import com.vnu.trak_in.leave.usecase.initvoluntaryleave.Command;
import com.vnu.trak_in.leave.usecase.initvoluntaryleave.Handler;
import com.vnu.trak_in.user.entity.event.VoluntaryCreated;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public final class LeaveListeners {
    private final Handler initVoluntaryLeaveHandler;

    public LeaveListeners(Handler initVoluntaryLeaveHandler) {
        this.initVoluntaryLeaveHandler = initVoluntaryLeaveHandler;
    }

    @EventListener(classes = {VoluntaryCreated.class})
    public void initializeLeave(VoluntaryCreated event) {
        this.initVoluntaryLeaveHandler.handle(new Command(event.getUserIdentificationNumber()));
    }
}
