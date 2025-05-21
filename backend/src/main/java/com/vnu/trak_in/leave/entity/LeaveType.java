package com.vnu.trak_in.leave.entity;

public enum LeaveType {
    ANNUAL_LEAVE("ANL", false),
    EDUCATIONAL_LEAVE("EDU", false),
    NON_CERTIFIED_SICK_LEAVE("NC_SL", false),
    CERTIFIED_SICK_LEAVE("C_SL", true);

    private final String code;
    private final Boolean needCertificate;

    LeaveType(String code, Boolean needCertificate) {
        this.code = code;
        this.needCertificate = needCertificate;
    }

    public String getCode() {
        return this.code;
    }

    public boolean equals(LeaveType l) {
        return this.code.equals(l.code);
    }
}