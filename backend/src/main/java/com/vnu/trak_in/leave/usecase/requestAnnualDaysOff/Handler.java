package com.vnu.trak_in.leave.usecase.requestAnnualDaysOff;

import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.leave.entity.*;
import com.vnu.trak_in.leave.service.RequestedDaysCalculator;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import org.springframework.stereotype.Component;

@Component(value = "request_annual_days_off")
public final class Handler {
    private final VoluntaryRepository voluntaryRepository;
    private final RequestedDaysCalculator calculator;

    public Handler(VoluntaryRepository voluntaryRepository, RequestedDaysCalculator calculator) {
        this.voluntaryRepository = voluntaryRepository;
        this.calculator = calculator;
    }

    public void handle(Command command) {
        Voluntary voluntary = this.voluntaryRepository.findByUsername(command.getVoluntaryName()).orElseThrow(() -> new EntityNotFoundException("Voluntary not found."));
        Day requestedDays = this.calculator.calculate(command.getStartingDate(), command.getEndingDate(), command.isHalfDay());
        Request request = new Request(LeaveType.ANNUAL_LEAVE, requestedDays, command.getStartingDate(), command.getEndingDate());
        voluntary.addLeaveRequest(request);

        this.voluntaryRepository.save(voluntary);
    }
}
