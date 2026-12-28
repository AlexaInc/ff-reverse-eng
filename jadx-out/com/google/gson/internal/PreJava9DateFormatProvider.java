package com.google.gson.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class PreJava9DateFormatProvider {
    private PreJava9DateFormatProvider() {
    }

    private static java.lang.String getDatePartOfDateTimePattern(int i9) {
        if (i9 == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (i9 == 1) {
            return "MMMM d, yyyy";
        }
        if (i9 == 2) {
            return "MMM d, yyyy";
        }
        if (i9 == 3) {
            return "M/d/yy";
        }
        throw new java.lang.IllegalArgumentException("Unknown DateFormat style: " + i9);
    }

    private static java.lang.String getTimePartOfDateTimePattern(int i9) {
        if (i9 == 0 || i9 == 1) {
            return "h:mm:ss a z";
        }
        if (i9 == 2) {
            return "h:mm:ss a";
        }
        if (i9 == 3) {
            return "h:mm a";
        }
        throw new java.lang.IllegalArgumentException("Unknown DateFormat style: " + i9);
    }

    public static java.text.DateFormat getUsDateTimeFormat(int i9, int i10) {
        return new java.text.SimpleDateFormat(getDatePartOfDateTimePattern(i9) + " " + getTimePartOfDateTimePattern(i10), java.util.Locale.US);
    }
}
