package com.vnu.trak_in.controllers.manager;

import com.vnu.trak_in.controllers.manager.request.Approve;
import com.vnu.trak_in.leave.usecase.approve.Command;
import com.vnu.trak_in.leave.usecase.approve.Handler;
import com.vnu.trak_in.readmodel.leave.LeaveDTO;
import com.vnu.trak_in.readmodel.leave.LeaveFetcher;
import com.vnu.trak_in.readmodel.leave.Query;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.repository.ManagerRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController(value = "manager_leave_controller")
@RequestMapping("/api/manager/leave")
public class LeaveController {
    private final ManagerRepository managerRepository;
    private final LeaveFetcher leaveFetcher;
    private final Handler approveRequestHandler;

    public LeaveController(ManagerRepository managerRepository, LeaveFetcher leaveFetcher, Handler approveRequestHandler) {
        this.managerRepository = managerRepository;
        this.leaveFetcher = leaveFetcher;
        this.approveRequestHandler = approveRequestHandler;
    }

    @GetMapping("/all")
    public List<LeaveDTO> all(@AuthenticationPrincipal UserDetails userDetails) {
        Manager manager = this.managerRepository.getByUsername(userDetails.getUsername());

        return this.leaveFetcher.all(new Query(manager));
    }

    @PostMapping("/approve")
    public ResponseEntity<Void> approve(@RequestBody @Valid Approve request, @AuthenticationPrincipal UserDetails userDetails) {
        Manager manager = this.managerRepository.getByUsername(userDetails.getUsername());
        this.approveRequestHandler.handle(new Command(request.getId(), manager.getId()));

        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}
