package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
class u {

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.android.material.datepicker.u f20612c = new com.google.android.material.datepicker.u(null, null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Long f20613a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.TimeZone f20614b;

    private u(java.lang.Long l9, java.util.TimeZone timeZone) {
        this.f20613a = l9;
        this.f20614b = timeZone;
    }

    static com.google.android.material.datepicker.u c() {
        return f20612c;
    }

    java.util.Calendar a() {
        return b(this.f20614b);
    }

    java.util.Calendar b(java.util.TimeZone timeZone) {
        java.util.Calendar calendar = timeZone == null ? java.util.Calendar.getInstance() : java.util.Calendar.getInstance(timeZone);
        java.lang.Long l9 = this.f20613a;
        if (l9 != null) {
            calendar.setTimeInMillis(l9.longValue());
        }
        return calendar;
    }
}
