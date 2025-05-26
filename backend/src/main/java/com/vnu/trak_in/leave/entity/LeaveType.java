package com.vnu.trak_in.leave.entity;

public enum LeaveType {
    ANNUAL_LEAVE("AN", false),
    EDUCATIONAL_LEAVE("EDU", false),
    NON_CERTIFIED_SICK_LEAVE("NCS", false),
    CERTIFIED_SICK_LEAVE("CS", true),
    MATERNITY_LEAVE("MAT", true),
    PARENTAL_LEAVE("PAR", true);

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