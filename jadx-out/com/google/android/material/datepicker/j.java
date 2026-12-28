package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class j {
    static V.c a(java.lang.Long l9, java.lang.Long l10) {
        return b(l9, l10, null);
    }

    static V.c b(java.lang.Long l9, java.lang.Long l10, java.text.SimpleDateFormat simpleDateFormat) {
        if (l9 == null && l10 == null) {
            return V.c.a(null, null);
        }
        if (l9 == null) {
            return V.c.a(null, d(l10.longValue(), simpleDateFormat));
        }
        if (l10 == null) {
            return V.c.a(d(l9.longValue(), simpleDateFormat), null);
        }
        java.util.Calendar p9 = com.google.android.material.datepicker.A.p();
        java.util.Calendar r9 = com.google.android.material.datepicker.A.r();
        r9.setTimeInMillis(l9.longValue());
        java.util.Calendar r10 = com.google.android.material.datepicker.A.r();
        r10.setTimeInMillis(l10.longValue());
        if (simpleDateFormat != null) {
            return V.c.a(simpleDateFormat.format(new java.util.Date(l9.longValue())), simpleDateFormat.format(new java.util.Date(l10.longValue())));
        }
        return r9.get(1) == r10.get(1) ? r9.get(1) == p9.get(1) ? V.c.a(g(l9.longValue(), java.util.Locale.getDefault()), g(l10.longValue(), java.util.Locale.getDefault())) : V.c.a(g(l9.longValue(), java.util.Locale.getDefault()), n(l10.longValue(), java.util.Locale.getDefault())) : V.c.a(n(l9.longValue(), java.util.Locale.getDefault()), n(l10.longValue(), java.util.Locale.getDefault()));
    }

    static java.lang.String c(long j9) {
        return d(j9, null);
    }

    static java.lang.String d(long j9, java.text.SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat != null ? simpleDateFormat.format(new java.util.Date(j9)) : q(j9) ? f(j9) : m(j9);
    }

    static java.lang.String e(android.content.Context context, long j9, boolean z9, boolean z10, boolean z11) {
        java.lang.String j10 = j(j9);
        if (z9) {
            j10 = java.lang.String.format(context.getString(w4.h.f31387H), j10);
        }
        return z10 ? java.lang.String.format(context.getString(w4.h.f31383D), j10) : z11 ? java.lang.String.format(context.getString(w4.h.f31411r), j10) : j10;
    }

    static java.lang.String f(long j9) {
        return g(j9, java.util.Locale.getDefault());
    }

    static java.lang.String g(long j9, java.util.Locale locale) {
        java.lang.String format;
        if (android.os.Build.VERSION.SDK_INT < 24) {
            return com.google.android.material.datepicker.A.l(locale).format(new java.util.Date(j9));
        }
        format = com.google.android.material.datepicker.A.c(locale).format(new java.util.Date(j9));
        return format;
    }

    static java.lang.String h(long j9) {
        return i(j9, java.util.Locale.getDefault());
    }

    static java.lang.String i(long j9, java.util.Locale locale) {
        java.lang.String format;
        if (android.os.Build.VERSION.SDK_INT < 24) {
            return com.google.android.material.datepicker.A.j(locale).format(new java.util.Date(j9));
        }
        format = com.google.android.material.datepicker.A.m(locale).format(new java.util.Date(j9));
        return format;
    }

    static java.lang.String j(long j9) {
        return q(j9) ? h(j9) : o(j9);
    }

    static java.lang.String k(android.content.Context context, int i9) {
        return com.google.android.material.datepicker.A.p().get(1) == i9 ? java.lang.String.format(context.getString(w4.h.f31416w), java.lang.Integer.valueOf(i9)) : java.lang.String.format(context.getString(w4.h.f31417x), java.lang.Integer.valueOf(i9));
    }

    static java.lang.String l(long j9) {
        java.lang.String format;
        if (android.os.Build.VERSION.SDK_INT < 24) {
            return android.text.format.DateUtils.formatDateTime(null, j9, 8228);
        }
        format = com.google.android.material.datepicker.A.u(java.util.Locale.getDefault()).format(new java.util.Date(j9));
        return format;
    }

    static java.lang.String m(long j9) {
        return n(j9, java.util.Locale.getDefault());
    }

    static java.lang.String n(long j9, java.util.Locale locale) {
        java.lang.String format;
        if (android.os.Build.VERSION.SDK_INT < 24) {
            return com.google.android.material.datepicker.A.k(locale).format(new java.util.Date(j9));
        }
        format = com.google.android.material.datepicker.A.t(locale).format(new java.util.Date(j9));
        return format;
    }

    static java.lang.String o(long j9) {
        return p(j9, java.util.Locale.getDefault());
    }

    static java.lang.String p(long j9, java.util.Locale locale) {
        java.lang.String format;
        if (android.os.Build.VERSION.SDK_INT < 24) {
            return com.google.android.material.datepicker.A.j(locale).format(new java.util.Date(j9));
        }
        format = com.google.android.material.datepicker.A.v(locale).format(new java.util.Date(j9));
        return format;
    }

    private static boolean q(long j9) {
        java.util.Calendar p9 = com.google.android.material.datepicker.A.p();
        java.util.Calendar r9 = com.google.android.material.datepicker.A.r();
        r9.setTimeInMillis(j9);
        return p9.get(1) == r9.get(1);
    }
}
