package com.vnu.trak_in.controllers.volunteer;

import com.vnu.trak_in.controllers.volunteer.request.RequestLeave;
import com.vnu.trak_in.leave.usecase.requestAnnualDaysOff.Command;
import com.vnu.trak_in.leave.usecase.requestAnnualDaysOff.Handler;
import com.vnu.trak_in.readmodel.leave.LeaveDTO;
import com.vnu.trak_in.readmodel.leave.LeaveFetcher;
import com.vnu.trak_in.readmodel.leave.Query;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController(value = "volunteer_leave_controller")
@RequestMapping("/api/volunteer/leave")
public class LeaveController {
    private final Handler requestAnnualLeave;
    private final VoluntaryRepository repository;
    private final LeaveFetcher fetcher;

    public LeaveController(
            Handler requestAnnualLeave,
            VoluntaryRepository repository,
            LeaveFetcher fetcher
    ) {
        this.requestAnnualLeave = requestAnnualLeave;
        this.repository = repository;
        this.fetcher = fetcher;
    }

    @PostMapping("/request_annual")
    public ResponseEntity<Void> requestAnnual(@RequestBody @Valid RequestLeave request, @AuthenticationPrincipal UserDetails userDetails) {
        this.requestAnnualLeave.handle(new Command(
                userDetails.getUsername(),
                request.getStartingDate(),
                request.getStartingDate(),
                request.isHalfDay()
        ));

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/all")
    public List<LeaveDTO> all(@AuthenticationPrincipal UserDetails userDetails) {
        Voluntary volunteer = this.repository.findByUsername(userDetails.getUsername()).orElseThrow(EntityNotFoundException::new);

        return this.fetcher.all(new Query(volunteer));
    }
}
