package com.google.gson.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class NumberLimits {
    private static final int MAX_NUMBER_STRING_LENGTH = 10000;

    private NumberLimits() {
    }

    private static void checkNumberStringLength(java.lang.String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new java.lang.NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    public static java.math.BigDecimal parseBigDecimal(java.lang.String str) throws java.lang.NumberFormatException {
        checkNumberStringLength(str);
        java.math.BigDecimal bigDecimal = new java.math.BigDecimal(str);
        if (java.lang.Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new java.lang.NumberFormatException("Number has unsupported scale: " + str);
    }

    public static java.math.BigInteger parseBigInteger(java.lang.String str) throws java.lang.NumberFormatException {
        checkNumberStringLength(str);
        return new java.math.BigInteger(str);
    }
}
