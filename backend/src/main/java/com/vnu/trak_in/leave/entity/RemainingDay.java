package com.vnu.trak_in.leave.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class RemainingDay {
    @Column(nullable = false)
    private Integer intPart;

    @Column(nullable = false)
    private Integer decimalPart;

    public RemainingDay(Integer intPart, Integer decimalPart) {
        this.intPart = intPart;
        if (decimalPart != 5 && decimalPart != 0) {
            throw new RuntimeException("Decimal part should be equal to 5 or 0");
        }
        this.decimalPart = decimalPart;
    }

    public static RemainingDay zero() {
        return new RemainingDay(0, 0);
    }

    public RemainingDay(float f) {
        this.intPart = this.makeIntegerPart(f);
        this.decimalPart = this.makeDecimalPart(f);
    }

    public RemainingDay() {
    }

    public Integer getIntPart() {
        return intPart;
    }

    public Integer getDecimalPart() {
        return decimalPart;
    }

    public Float toFloat() {
        return this.intPart + this.decimalPart / 10.0F;
    }

    private Integer makeIntegerPart(float f) {
        float decimalPart = f - (int) f * 10;
        return decimalPart <= 5 ? (int) f : (int) f + 1;
    }

    private Integer makeDecimalPart(float f) {
        float decimalPart = f - (int) f * 10;
        if (decimalPart == 0) {
            return 0;
        }
        return decimalPart <= 5 ? 5 : 0;
    }

    public boolean equalsTo(RemainingDay r) {
        return Objects.equals(r.intPart, this.intPart) && Objects.equals(r.decimalPart, this.decimalPart);
    }

    public RemainingDay add(float r) {
        return new RemainingDay(this.toFloat() + r);
    }

    public RemainingDay add(RemainingDay r) {
        return new RemainingDay(this.toFloat() + r.toFloat());
    }
}
