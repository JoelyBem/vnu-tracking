package com.vnu.trak_in.leave.usecase.initvoluntaryleave;

import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.leave.entity.LeaveType;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.leave.service.AnnualLeaveCalculator;
import com.vnu.trak_in.leave.service.EducationalLeaveCalculator;
import com.vnu.trak_in.leave.service.SickLeaveCalculator;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import org.springframework.stereotype.Service;

@Service("init_leave_for_voluntary")
public class Handler {
    private final VoluntaryRepository voluntaryRepository;
    private final AnnualLeaveCalculator annualLeaveCalculator;
    private final EducationalLeaveCalculator educationalLeaveCalculator;

    public Handler(VoluntaryRepository voluntaryRepository, AnnualLeaveCalculator annualLeaveCalculator, EducationalLeaveCalculator educationalLeaveCalculator) {
        this.voluntaryRepository = voluntaryRepository;
        this.annualLeaveCalculator = annualLeaveCalculator;
        this.educationalLeaveCalculator = educationalLeaveCalculator;
    }

    public void handle(Command command) {
        Voluntary voluntary = this.voluntaryRepository.findByIdentificationNumber(command.getIdentificationNumber()).orElseThrow(() -> new EntityNotFoundException("Voluntary not found."));
        this.initAnnualLeave(voluntary);
        this.initEducationalLeave(voluntary);
        this.initEducationalSickLeaves(voluntary);

        this.voluntaryRepository.save(voluntary);
    }

    private void initAnnualLeave(Voluntary voluntary) {
        RemainingLeave annualRemainingLeave = RemainingLeave.annual(this.makeId(voluntary, LeaveType.ANNUAL_LEAVE), annualLeaveCalculator.remainingDaysOffUntilToday(voluntary.getContract().getEodDate()));
        voluntary.addRemainingLeave(annualRemainingLeave);
    }

    private void initEducationalLeave(Voluntary voluntary) {
        RemainingLeave educational = RemainingLeave.educational(this.makeId(voluntary, LeaveType.EDUCATIONAL_LEAVE), educationalLeaveCalculator.startRemainingDays(voluntary.getContract().getEodDate(), voluntary.getContract().getContractDuration()));
        voluntary.addRemainingLeave(educational);
    }

    private void initEducationalSickLeaves(Voluntary voluntary) {
        RemainingLeave NCSL = RemainingLeave.nonCertifiedSick(this.makeId(voluntary, LeaveType.NON_CERTIFIED_SICK_LEAVE));
        RemainingLeave CSL = RemainingLeave.certifiedSick(
                this.makeId(voluntary, LeaveType.CERTIFIED_SICK_LEAVE),
                SickLeaveCalculator.remainingDaysForCertifiedForAGivenDuration(voluntary.getContract().getContractDuration())
        );
        voluntary.addRemainingLeave(NCSL);
        voluntary.addRemainingLeave(CSL);
    }

    private String makeId(Voluntary v, LeaveType type) {
        return type + "_" + v.getId();
    }
}
