package com.vnu.trak_in.leave.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter
public class LeaveTypeConverter implements AttributeConverter<LeaveType, String> {
    @Override
    public String convertToDatabaseColumn(LeaveType leaveType) {
        return leaveType.getCode();
    }

    @Override
    public LeaveType convertToEntityAttribute(String s) {
        if (s == null) {
            return null;
        }

        return Stream.of(LeaveType.values())
                .filter(c -> c.getCode().equals(s))
                .findFirst()
                .orElseThrow(IllegalArgumentException::new);
    }
}
