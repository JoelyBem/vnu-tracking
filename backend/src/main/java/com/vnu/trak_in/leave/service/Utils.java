package com.vnu.trak_in.leave.service;

public class Utils {
    public static Float roundOffLeaveDays(Float days) {
        int integerPart = days.intValue();
        float decimalPart = days - integerPart;

        if (decimalPart < 0.25) {
            return (float) integerPart;
        }
        if (decimalPart < 0.75) {
            return integerPart + 0.5F;
        }
        return (float) integerPart + 1;
    }
}
