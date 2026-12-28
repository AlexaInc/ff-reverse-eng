package com.google.gson.internal.bind.util;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ISO8601Utils {
    private static final java.lang.String UTC_ID = "UTC";
    private static final java.util.TimeZone TIMEZONE_UTC = j$.util.DesugarTimeZone.getTimeZone(UTC_ID);

    private ISO8601Utils() {
    }

    private static boolean checkOffset(java.lang.String str, int i9, char c9) {
        return i9 < str.length() && str.charAt(i9) == c9;
    }

    public static java.lang.String format(java.util.Date date) {
        return format(date, false, TIMEZONE_UTC);
    }

    private static int indexOfNonDigit(java.lang.String str, int i9) {
        while (i9 < str.length()) {
            char charAt = str.charAt(i9);
            if (charAt < '0' || charAt > '9') {
                return i9;
            }
            i9++;
        }
        return str.length();
    }

    private static void padInt(java.lang.StringBuilder sb, int i9, int i10) {
        java.lang.String num = java.lang.Integer.toString(i9);
        for (int length = i10 - num.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(num);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00df A[Catch: IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, TryCatch #2 {IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x005b, B:20:0x006b, B:21:0x006d, B:23:0x0079, B:24:0x007c, B:26:0x0082, B:30:0x008c, B:35:0x009c, B:37:0x00a4, B:42:0x00d9, B:44:0x00df, B:46:0x00e5, B:47:0x0192, B:52:0x00ef, B:53:0x010a, B:54:0x010b, B:57:0x0127, B:59:0x0134, B:62:0x013d, B:64:0x015c, B:67:0x016b, B:68:0x018d, B:70:0x0190, B:71:0x0116, B:72:0x01c3, B:73:0x01ca, B:74:0x00bc, B:75:0x00bf), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c3 A[Catch: IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, TryCatch #2 {IllegalArgumentException -> 0x004e, IndexOutOfBoundsException -> 0x0051, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x005b, B:20:0x006b, B:21:0x006d, B:23:0x0079, B:24:0x007c, B:26:0x0082, B:30:0x008c, B:35:0x009c, B:37:0x00a4, B:42:0x00d9, B:44:0x00df, B:46:0x00e5, B:47:0x0192, B:52:0x00ef, B:53:0x010a, B:54:0x010b, B:57:0x0127, B:59:0x0134, B:62:0x013d, B:64:0x015c, B:67:0x016b, B:68:0x018d, B:70:0x0190, B:71:0x0116, B:72:0x01c3, B:73:0x01ca, B:74:0x00bc, B:75:0x00bf), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Date parse(java.lang.String r18, java.text.ParsePosition r19) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.util.ISO8601Utils.parse(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    private static int parseInt(java.lang.String str, int i9, int i10) throws java.lang.NumberFormatException {
        int i11;
        int i12;
        if (i9 < 0 || i10 > str.length() || i9 > i10) {
            throw new java.lang.NumberFormatException(str);
        }
        if (i9 < i10) {
            i12 = i9 + 1;
            int digit = java.lang.Character.digit(str.charAt(i9), 10);
            if (digit < 0) {
                throw new java.lang.NumberFormatException("Invalid number: " + str.substring(i9, i10));
            }
            i11 = -digit;
        } else {
            i11 = 0;
            i12 = i9;
        }
        while (i12 < i10) {
            int i13 = i12 + 1;
            int digit2 = java.lang.Character.digit(str.charAt(i12), 10);
            if (digit2 < 0) {
                throw new java.lang.NumberFormatException("Invalid number: " + str.substring(i9, i10));
            }
            i11 = (i11 * 10) - digit2;
            i12 = i13;
        }
        return -i11;
    }

    public static java.lang.String format(java.util.Date date, boolean z9) {
        return format(date, z9, TIMEZONE_UTC);
    }

    public static java.lang.String format(java.util.Date date, boolean z9, java.util.TimeZone timeZone) {
        java.util.GregorianCalendar gregorianCalendar = new java.util.GregorianCalendar(timeZone, java.util.Locale.US);
        gregorianCalendar.setTime(date);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(19 + (z9 ? 4 : 0) + (timeZone.getRawOffset() == 0 ? 1 : 6));
        padInt(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        padInt(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        padInt(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        padInt(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        padInt(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        padInt(sb, gregorianCalendar.get(13), 2);
        if (z9) {
            sb.append(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
            padInt(sb, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i9 = offset / 60000;
            int abs = java.lang.Math.abs(i9 / 60);
            int abs2 = java.lang.Math.abs(i9 % 60);
            sb.append(offset >= 0 ? '+' : '-');
            padInt(sb, abs, 2);
            sb.append(':');
            padInt(sb, abs2, 2);
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }
}
