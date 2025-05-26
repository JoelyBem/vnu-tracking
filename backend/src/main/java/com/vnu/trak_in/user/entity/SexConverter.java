package com.vnu.trak_in.user.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter
public class SexConverter implements AttributeConverter<Sex, String> {
    @Override
    public String convertToDatabaseColumn(Sex sex) {
        return sex.getCode();
    }

    @Override
    public Sex convertToEntityAttribute(String s) {
        if (s == null) {
            throw new RuntimeException("Can't transform null to sex.");
        }

        return Stream.of(Sex.values())
                .filter(c -> c.getCode().equals(s))
                .findFirst()
                .orElseThrow(IllegalArgumentException::new);
    }
}
