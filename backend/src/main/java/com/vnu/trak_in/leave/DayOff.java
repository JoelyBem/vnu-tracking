package com.vnu.trak_in.leave;

import com.vnu.trak_in.leave.entity.Day;

public class DayOff {
    public final static Day ANNUAL_LEAVE_PER_MONTH = new Day(2, 5);

    public final static Day MAX_ANNUAL_LEAVE_ACCUMULATION = new Day(30, 0);

    public final static Day ANNUAL_LEAVE_BETWEEN_SECOND_AND_SIXTEEN = new Day(2, 0);

    public final static Day ANNUAL_LEAVE_AFTER_SIXTEEN = new Day(1, 0);

    public final static Day MAX_ADVANCE_ON_LEAVE = new Day(10, 0);

    public final static Day EDUCATIONAL_LEAVE_FOR_TWELVE_MONTHS = new Day(10, 0);

    public final static Day NON_CERTIFIED_SICK_LEAVES = new Day(7, 0);

    public final static Day CERTIFIED_SICK_LEAVE = new Day(30, 0);
}
