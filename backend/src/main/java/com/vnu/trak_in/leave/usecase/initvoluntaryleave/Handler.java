package com.vnu.trak_in.leave.usecase.initvoluntaryleave;

import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.leave.service.LeaveFactory;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import org.springframework.stereotype.Service;

@Service("init_leave_for_voluntary")
public class Handler {
    private final VoluntaryRepository voluntaryRepository;
    private final LeaveFactory leaveFactory;

    public Handler(VoluntaryRepository voluntaryRepository, LeaveFactory leaveFactory) {
        this.voluntaryRepository = voluntaryRepository;
        this.leaveFactory = leaveFactory;
    }

    public void handle(Command command) {
        Voluntary voluntary = this.voluntaryRepository.findByIdentificationNumber(command.getIdentificationNumber()).orElseThrow(() -> new EntityNotFoundException("Voluntary not found."));
        this.initAnnualLeave(voluntary);
        this.initEducationalLeave(voluntary);
        this.initEducationalSickLeaves(voluntary);

        this.voluntaryRepository.save(voluntary);
    }

    private void initAnnualLeave(Voluntary voluntary) {
        RemainingLeave annualRemainingLeave = this.leaveFactory.makeRemainingAnnualLeave(voluntary);
        voluntary.addRemainingLeave(annualRemainingLeave);
    }

    private void initEducationalLeave(Voluntary voluntary) {
        RemainingLeave educational = this.leaveFactory.makeRemainingEducationalLeave(voluntary);
        voluntary.addRemainingLeave(educational);
    }

    private void initEducationalSickLeaves(Voluntary voluntary) {
        RemainingLeave nCSL = RemainingLeave.nonCertifiedSick(voluntary);
        RemainingLeave cSL = RemainingLeave.certifiedSick(voluntary);
        voluntary.addRemainingLeave(nCSL);
        voluntary.addRemainingLeave(cSL);
    }
}
