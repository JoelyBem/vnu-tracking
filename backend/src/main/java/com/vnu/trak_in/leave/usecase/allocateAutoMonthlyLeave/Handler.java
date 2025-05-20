package com.vnu.trak_in.leave.usecase.allocateAutoMonthlyLeave;

import com.vnu.trak_in.leave.entity.LeaveType;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.leave.service.AnnualLeaveCalculator;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("monthlyLeaveAllocation")
public class Handler {
    private final VoluntaryRepository repository;
    private final AnnualLeaveCalculator annualLeaveCalculator;

    public Handler(VoluntaryRepository repository, AnnualLeaveCalculator annualLeaveCalculator) {
        this.repository = repository;
        this.annualLeaveCalculator = annualLeaveCalculator;
    }

    @Transactional
    public void handle() {
        List<Voluntary> voluntaries = this.repository.findAllByEnabled(true);
        for (Voluntary voluntary: voluntaries) {
            this.handleOne(voluntary);
        }
    }

    private void handleOne(Voluntary voluntary) {
        RemainingLeave annual = voluntary.getRemainingLeave(LeaveType.ANNUAL_LEAVE);
        annual.changeRemainingDays(this.annualLeaveCalculator.allocateMonthlyDaysOff(annual.getRemainingDays()));
        this.repository.save(voluntary);
    }
}
