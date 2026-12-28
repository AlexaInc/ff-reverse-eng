package io.jsonwebtoken.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DateFormats {
    private static final java.lang.ThreadLocal<java.text.DateFormat> ISO_8601 = new java.lang.ThreadLocal<java.text.DateFormat>() { // from class: io.jsonwebtoken.lang.DateFormats.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public java.text.DateFormat initialValue() {
            java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat(io.jsonwebtoken.lang.DateFormats.ISO_8601_PATTERN);
            simpleDateFormat.setTimeZone(j$.util.DesugarTimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    };
    private static final java.lang.ThreadLocal<java.text.DateFormat> ISO_8601_MILLIS = new java.lang.ThreadLocal<java.text.DateFormat>() { // from class: io.jsonwebtoken.lang.DateFormats.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public java.text.DateFormat initialValue() {
            java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat(io.jsonwebtoken.lang.DateFormats.ISO_8601_MILLIS_PATTERN);
            simpleDateFormat.setTimeZone(j$.util.DesugarTimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    };
    private static final java.lang.String ISO_8601_MILLIS_PATTERN = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
    private static final java.lang.String ISO_8601_PATTERN = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    public static java.lang.String formatIso8601(java.util.Date date) {
        return formatIso8601(date, true);
    }

    public static java.util.Date parseIso8601Date(java.lang.String str) throws java.text.ParseException {
        io.jsonwebtoken.lang.Assert.notNull(str, "String argument cannot be null.");
        return str.lastIndexOf(46) > -1 ? ISO_8601_MILLIS.get().parse(str) : ISO_8601.get().parse(str);
    }

    public static java.lang.String formatIso8601(java.util.Date date, boolean z9) {
        return z9 ? ISO_8601_MILLIS.get().format(date) : ISO_8601.get().format(date);
    }
}
