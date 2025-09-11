package com.vnu.trak_in.leave.usecase.approve;

import com.vnu.trak_in.leave.entity.Request;
import com.vnu.trak_in.leave.repository.LeaveRepository;
import com.vnu.trak_in.leave.service.RequestApprover;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.repository.ManagerRepository;
import org.springframework.stereotype.Component;

@Component(value = "approve_request_leave")
public class Handler {
    private final LeaveRepository leaveRepository;
    private final ManagerRepository managerRepository;
    private final RequestApprover approver;

    public Handler(LeaveRepository leaveRepository, RequestApprover approver, ManagerRepository managerRepository) {
        this.leaveRepository = leaveRepository;
        this.approver = approver;
        this.managerRepository = managerRepository;
    }

    public void handle(Command command) {
        Request request = this.leaveRepository.getById(command.getId());
        Manager manager = this.managerRepository.getById(command.getManagerId());
        this.approver.approve(manager, request);
    }
}
