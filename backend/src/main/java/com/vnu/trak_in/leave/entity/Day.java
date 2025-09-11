package com.vnu.trak_in.leave.entity;

import com.vnu.trak_in.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class Day {
    @Column(nullable = false)
    private long intPart;

    @Column(nullable = false)
    private int decimalPart;

    public Day(long intPart, int decimalPart) {
        this.intPart = intPart;
        if (decimalPart != 5 && decimalPart != 0) {
            throw new RuntimeException("Decimal part should be equal to 5 or 0");
        }
        this.decimalPart = decimalPart;
    }

    public static Day zero() {
        return new Day(0, 0);
    }

    public Day(float f) {
        this.intPart = this.makeIntegerPart(f);
        this.decimalPart = this.makeDecimalPart(f);
    }

    public Day() {
    }

    public long getIntPart() {
        return intPart;
    }

    public int getDecimalPart() {
        return decimalPart;
    }

    public Float toFloat() {
        return this.intPart + this.decimalPart / 10.0F;
    }

    private int makeIntegerPart(float f) {
        float decimalPart = f - (int) f * 10;
        return decimalPart <= 5 ? (int) f : (int) f + 1;
    }

    private int makeDecimalPart(float f) {
        float decimalPart = f - (int) f * 10;
        if (decimalPart == 0) {
            return 0;
        }
        return decimalPart <= 5 ? 5 : 0;
    }

    public boolean equalsTo(Day r) {
        return Objects.equals(r.intPart, this.intPart) && Objects.equals(r.decimalPart, this.decimalPart);
    }

    public Day add(float r) {
        return new Day(this.toFloat() + r);
    }

    public Day add(Day r) {
        return new Day(this.toFloat() + r.toFloat());
    }

    public boolean isGreaterOrEqualThan(Day d) {
        if (this.intPart > d.intPart) {
            return true;
        }
        if (this.intPart == d.intPart && this.decimalPart >= d.decimalPart) {
            return true;
        }
        return false;
    }

    public boolean hasDecimal() {
        return this.decimalPart != 0;
    }

    public void substract(Day day) {
        float value = this.toFloat() - day.toFloat();
        if (value <= 0) {
            throw new DomainException("Remaining day can't be less than 0.");
        }
        this.intPart = this.makeIntegerPart(value);
        this.decimalPart = this.makeDecimalPart(value);
    }

    public boolean isLessOrEqualThan(Day d) {
        if (this.intPart < d.intPart) {
            return true;
        }
        if (this.intPart == d.intPart && this.decimalPart < d.decimalPart) {
            return true;
        }
        return false;
    }
}
