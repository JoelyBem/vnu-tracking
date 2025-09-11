package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.exception.NotEnoughLeaveBalanceException;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.leave.entity.Request;
import com.vnu.trak_in.leave.repository.LeaveRepository;
import com.vnu.trak_in.user.entity.Manager;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class RequestApprover {

    private final LeaveRepository leaveRepository;

    public RequestApprover(LeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }
    
    public void approve(Manager manager, Request request) {
        RemainingLeave remaining = request.getVoluntary().getRemainingLeave(request.getType());
        if (!request.getVoluntary().isUnderManagement(manager)) {
            throw new DomainException("Volunteer's isn't directed by the manager.");
        }
        if (remaining.getRemainingDays().isLessOrEqualThan(request.getRequestedDays())) {
            throw new NotEnoughLeaveBalanceException("Not enough remaining days.");
        }
        remaining.substract(request.getRequestedDays());
        request.approve();
        leaveRepository.save(request);
    }
}
