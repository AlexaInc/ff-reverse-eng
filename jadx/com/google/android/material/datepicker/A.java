package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class A {

    /* renamed from: a, reason: collision with root package name */
    static AtomicReference f17337a = new AtomicReference();

    static long a(long j5) {
        Calendar r5 = r();
        r5.setTimeInMillis(j5);
        return f(r5).getTimeInMillis();
    }

    private static int b(String str, String str2, int i5, int i6) {
        while (i6 >= 0 && i6 < str.length() && str2.indexOf(str.charAt(i6)) == -1) {
            if (str.charAt(i6) == '\'') {
                do {
                    i6 += i5;
                    if (i6 >= 0 && i6 < str.length()) {
                    }
                } while (str.charAt(i6) != '\'');
            }
            i6 += i5;
        }
        return i6;
    }

    static DateFormat c(Locale locale) {
        return d("MMMd", locale);
    }

    private static DateFormat d(String str, Locale locale) {
        DateFormat instanceForSkeleton;
        DisplayContext displayContext;
        instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(q());
        displayContext = DisplayContext.CAPITALIZATION_FOR_STANDALONE;
        instanceForSkeleton.setContext(displayContext);
        return instanceForSkeleton;
    }

    static String e(String str) {
        return str.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    static Calendar f(Calendar calendar) {
        Calendar s5 = s(calendar);
        Calendar r5 = r();
        r5.set(s5.get(1), s5.get(2), s5.get(5));
        return r5;
    }

    static SimpleDateFormat g() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(e(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern()), Locale.getDefault());
        simpleDateFormat.setTimeZone(o());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    static String h(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(w4.h.f23474G);
        String string2 = resources.getString(w4.h.f23473F);
        String string3 = resources.getString(w4.h.f23472E);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", "d").replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    private static java.text.DateFormat i(int i5, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i5, locale);
        dateInstance.setTimeZone(o());
        return dateInstance;
    }

    static java.text.DateFormat j(Locale locale) {
        return i(0, locale);
    }

    static java.text.DateFormat k(Locale locale) {
        return i(2, locale);
    }

    static java.text.DateFormat l(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) k(locale);
        simpleDateFormat.applyPattern(w(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    static DateFormat m(Locale locale) {
        return d("MMMMEEEEd", locale);
    }

    static u n() {
        u uVar = (u) f17337a.get();
        return uVar == null ? u.c() : uVar;
    }

    private static TimeZone o() {
        return DesugarTimeZone.getTimeZone("UTC");
    }

    static Calendar p() {
        Calendar a5 = n().a();
        a5.set(11, 0);
        a5.set(12, 0);
        a5.set(13, 0);
        a5.set(14, 0);
        a5.setTimeZone(o());
        return a5;
    }

    private static android.icu.util.TimeZone q() {
        android.icu.util.TimeZone timeZone;
        timeZone = android.icu.util.TimeZone.getTimeZone("UTC");
        return timeZone;
    }

    static Calendar r() {
        return s(null);
    }

    static Calendar s(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(o());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    static DateFormat t(Locale locale) {
        return d("yMMMd", locale);
    }

    static DateFormat u(Locale locale) {
        return d("yMMMM", locale);
    }

    static DateFormat v(Locale locale) {
        return d("yMMMMEEEEd", locale);
    }

    private static String w(String str) {
        int b5 = b(str, "yY", 1, 0);
        if (b5 >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int b6 = b(str, "EMd", 1, b5);
        if (b6 < str.length()) {
            str2 = "EMd,";
        }
        return str.replace(str.substring(b(str, str2, -1, b5) + 1, b6), " ").trim();
    }
}
