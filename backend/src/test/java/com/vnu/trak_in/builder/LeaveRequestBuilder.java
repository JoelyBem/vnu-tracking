package com.vnu.trak_in.builder;

import com.vnu.trak_in.leave.entity.*;

import java.time.LocalDate;

public class LeaveRequestBuilder extends AbstractBuilder<Request>{
    public Day day;
    public LeaveType type;
    public LocalDate startingDate;
    public LocalDate endingDate;
    public Status status;

    public LeaveRequestBuilder withDay(Day day) {
        this.day = day;
        return this;
    }

    public LeaveRequestBuilder withType(LeaveType type) {
        this.type = type;
        return this;
    }

    public LeaveRequestBuilder withTrackingDate(LocalDate from, LocalDate to) {
        this.startingDate = from;
        this.endingDate = to;
        return this;
    }

    public LeaveRequestBuilder withStatus(Status status) {
        this.status = status;
        return this;
    }

    public LeaveRequestBuilder annual() {
        this.type = LeaveType.ANNUAL_LEAVE;
        return this;
    }

    public LeaveRequestBuilder pending() {
        this.status = Status.PENDING;
        return this;
    }

    @Override
    public Request build() {

        return new Request(
                this.type != null ? this.type : LeaveType.ANNUAL_LEAVE,
                this.day != null ? this.day :new Day(this.faker.random().nextInt(2), 0),
                this.startingDate != null ? this.startingDate : LocalDate.now(),
                this.endingDate != null ? this.endingDate : LocalDate.now()
        );
    }

    public static LeaveRequestBuilder instance() {
        return new LeaveRequestBuilder();
    }
}
