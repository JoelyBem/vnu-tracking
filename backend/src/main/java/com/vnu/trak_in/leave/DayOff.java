package com.vnu.trak_in.leave;

import com.vnu.trak_in.leave.entity.RemainingDay;

public class DayOff {
    public final static RemainingDay ANNUAL_LEAVE_PER_MONTH = new RemainingDay(2, 5);

    public final static RemainingDay MAX_ANNUAL_LEAVE_ACCUMULATION = new RemainingDay(30, 0);

    public final static RemainingDay ANNUAL_LEAVE_BETWEEN_SECOND_AND_SIXTEEN = new RemainingDay(2, 0);

    public final static RemainingDay ANNUAL_LEAVE_AFTER_SIXTEEN = new RemainingDay(1, 0);

    public final static RemainingDay MAX_ADVANCE_ON_LEAVE = new RemainingDay(10, 0);

    public final static RemainingDay EDUCATIONAL_LEAVE_FOR_TWELVE_MONTHS = new RemainingDay(10, 0);

    public final static RemainingDay NON_CERTIFIED_SICK_LEAVES = new RemainingDay(7, 0);

    public final static RemainingDay CERTIFIED_SICK_LEAVE = new RemainingDay(30, 0);
}
