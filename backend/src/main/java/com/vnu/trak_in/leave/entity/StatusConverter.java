package com.vnu.trak_in.leave.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class StatusConverter implements AttributeConverter<Status, String> {
    @Override
    public String convertToDatabaseColumn(Status status) {
        return status.toString();
    }

    @Override
    public Status convertToEntityAttribute(String s) {
        if (s == null) {
            return null;
        }

        return Status.valueOf(s);
    }
}
