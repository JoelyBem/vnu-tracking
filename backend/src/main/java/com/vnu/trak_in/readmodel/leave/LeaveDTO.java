package com.vnu.trak_in.readmodel.leave;

import com.vnu.trak_in.leave.entity.LeaveType;
import com.vnu.trak_in.leave.entity.Request;
import com.vnu.trak_in.leave.entity.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LeaveDTO {
    private final Integer id;
    private final String startingDate;
    private final String endingDate;
    private final String requestedOn;
    private final String type;
    private final String status;
    private final VoluntaryDTO voluntaryDTO;

    public LeaveDTO(Integer id, LocalDate startingDate, LocalDate endingDate, LocalDateTime requestedOn, LeaveType leaveType, Status status, VoluntaryDTO voluntaryDTO) {
        this.id = id;
        this.startingDate = startingDate.format(DateTimeFormatter.ISO_DATE);
        this.endingDate = endingDate.format(DateTimeFormatter.ISO_DATE);
        this.requestedOn = requestedOn.format(DateTimeFormatter.ISO_DATE_TIME);
        this.type = leaveType.toString();
        this.status = status.toString();
        this.voluntaryDTO = voluntaryDTO;
    }

    public static LeaveDTO fromRequest(Request request) {
        return new LeaveDTO(
                request.getId(),
                request.getRequestedDate().getFromDate(),
                request.getRequestedDate().getToDate(),
                request.getRequestedOn(),
                request.getType(),
                request.getStatus(),
                new VoluntaryDTO(request.getVoluntary().getId(), request.getVoluntary().getIdentificationNumber(), request.getVoluntary().getFirstName(), request.getVoluntary().getLastName())
        );
    }

    public String getStartingDate() {
        return startingDate;
    }

    public String getEndingDate() {
        return endingDate;
    }

    public String getRequestedOn() {
        return requestedOn;
    }

    public String getType() {
        return type;
    }

    public VoluntaryDTO getVoluntary() {
        return this.voluntaryDTO;
    }

    public Integer getId() {
        return this.id;
    }

    public String getStatus() {
        return this.status;
    }
}
