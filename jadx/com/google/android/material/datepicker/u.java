package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class u {

    /* renamed from: c, reason: collision with root package name */
    private static final u f17529c = new u(null, null);

    /* renamed from: a, reason: collision with root package name */
    private final Long f17530a;

    /* renamed from: b, reason: collision with root package name */
    private final TimeZone f17531b;

    private u(Long l5, TimeZone timeZone) {
        this.f17530a = l5;
        this.f17531b = timeZone;
    }

    static u c() {
        return f17529c;
    }

    Calendar a() {
        return b(this.f17531b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l5 = this.f17530a;
        if (l5 != null) {
            calendar.setTimeInMillis(l5.longValue());
        }
        return calendar;
    }
}
