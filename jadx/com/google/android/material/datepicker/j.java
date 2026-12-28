package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class j {
    static V.c a(Long l5, Long l6) {
        return b(l5, l6, null);
    }

    static V.c b(Long l5, Long l6, SimpleDateFormat simpleDateFormat) {
        if (l5 == null && l6 == null) {
            return V.c.a(null, null);
        }
        if (l5 == null) {
            return V.c.a(null, d(l6.longValue(), simpleDateFormat));
        }
        if (l6 == null) {
            return V.c.a(d(l5.longValue(), simpleDateFormat), null);
        }
        Calendar p5 = A.p();
        Calendar r5 = A.r();
        r5.setTimeInMillis(l5.longValue());
        Calendar r6 = A.r();
        r6.setTimeInMillis(l6.longValue());
        if (simpleDateFormat != null) {
            return V.c.a(simpleDateFormat.format(new Date(l5.longValue())), simpleDateFormat.format(new Date(l6.longValue())));
        }
        return r5.get(1) == r6.get(1) ? r5.get(1) == p5.get(1) ? V.c.a(g(l5.longValue(), Locale.getDefault()), g(l6.longValue(), Locale.getDefault())) : V.c.a(g(l5.longValue(), Locale.getDefault()), n(l6.longValue(), Locale.getDefault())) : V.c.a(n(l5.longValue(), Locale.getDefault()), n(l6.longValue(), Locale.getDefault()));
    }

    static String c(long j5) {
        return d(j5, null);
    }

    static String d(long j5, SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat != null ? simpleDateFormat.format(new Date(j5)) : q(j5) ? f(j5) : m(j5);
    }

    static String e(Context context, long j5, boolean z5, boolean z6, boolean z7) {
        String j6 = j(j5);
        if (z5) {
            j6 = String.format(context.getString(w4.h.f23475H), j6);
        }
        return z6 ? String.format(context.getString(w4.h.f23471D), j6) : z7 ? String.format(context.getString(w4.h.f23499r), j6) : j6;
    }

    static String f(long j5) {
        return g(j5, Locale.getDefault());
    }

    static String g(long j5, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return A.l(locale).format(new Date(j5));
        }
        format = A.c(locale).format(new Date(j5));
        return format;
    }

    static String h(long j5) {
        return i(j5, Locale.getDefault());
    }

    static String i(long j5, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return A.j(locale).format(new Date(j5));
        }
        format = A.m(locale).format(new Date(j5));
        return format;
    }

    static String j(long j5) {
        return q(j5) ? h(j5) : o(j5);
    }

    static String k(Context context, int i5) {
        return A.p().get(1) == i5 ? String.format(context.getString(w4.h.f23504w), Integer.valueOf(i5)) : String.format(context.getString(w4.h.f23505x), Integer.valueOf(i5));
    }

    static String l(long j5) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return DateUtils.formatDateTime(null, j5, 8228);
        }
        format = A.u(Locale.getDefault()).format(new Date(j5));
        return format;
    }

    static String m(long j5) {
        return n(j5, Locale.getDefault());
    }

    static String n(long j5, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return A.k(locale).format(new Date(j5));
        }
        format = A.t(locale).format(new Date(j5));
        return format;
    }

    static String o(long j5) {
        return p(j5, Locale.getDefault());
    }

    static String p(long j5, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return A.j(locale).format(new Date(j5));
        }
        format = A.v(locale).format(new Date(j5));
        return format;
    }

    private static boolean q(long j5) {
        Calendar p5 = A.p();
        Calendar r5 = A.r();
        r5.setTimeInMillis(j5);
        return p5.get(1) == r5.get(1);
    }
}
