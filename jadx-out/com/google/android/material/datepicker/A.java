package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class A {

    /* renamed from: a, reason: collision with root package name */
    static java.util.concurrent.atomic.AtomicReference f20420a = new java.util.concurrent.atomic.AtomicReference();

    static long a(long j9) {
        java.util.Calendar r9 = r();
        r9.setTimeInMillis(j9);
        return f(r9).getTimeInMillis();
    }

    private static int b(java.lang.String str, java.lang.String str2, int i9, int i10) {
        while (i10 >= 0 && i10 < str.length() && str2.indexOf(str.charAt(i10)) == -1) {
            if (str.charAt(i10) == '\'') {
                do {
                    i10 += i9;
                    if (i10 >= 0 && i10 < str.length()) {
                    }
                } while (str.charAt(i10) != '\'');
            }
            i10 += i9;
        }
        return i10;
    }

    static android.icu.text.DateFormat c(java.util.Locale locale) {
        return d("MMMd", locale);
    }

    private static android.icu.text.DateFormat d(java.lang.String str, java.util.Locale locale) {
        android.icu.text.DateFormat instanceForSkeleton;
        android.icu.text.DisplayContext displayContext;
        instanceForSkeleton = android.icu.text.DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(q());
        displayContext = android.icu.text.DisplayContext.CAPITALIZATION_FOR_STANDALONE;
        instanceForSkeleton.setContext(displayContext);
        return instanceForSkeleton;
    }

    static java.lang.String e(java.lang.String str) {
        return str.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    static java.util.Calendar f(java.util.Calendar calendar) {
        java.util.Calendar s9 = s(calendar);
        java.util.Calendar r9 = r();
        r9.set(s9.get(1), s9.get(2), s9.get(5));
        return r9;
    }

    static java.text.SimpleDateFormat g() {
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat(e(((java.text.SimpleDateFormat) java.text.DateFormat.getDateInstance(3, java.util.Locale.getDefault())).toPattern()), java.util.Locale.getDefault());
        simpleDateFormat.setTimeZone(o());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    static java.lang.String h(android.content.res.Resources resources, java.text.SimpleDateFormat simpleDateFormat) {
        java.lang.String pattern = simpleDateFormat.toPattern();
        java.lang.String string = resources.getString(w4.h.f31386G);
        java.lang.String string2 = resources.getString(w4.h.f31385F);
        java.lang.String string3 = resources.getString(w4.h.f31384E);
        if (java.util.Locale.getDefault().getLanguage().equals(java.util.Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", "d").replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    private static java.text.DateFormat i(int i9, java.util.Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i9, locale);
        dateInstance.setTimeZone(o());
        return dateInstance;
    }

    static java.text.DateFormat j(java.util.Locale locale) {
        return i(0, locale);
    }

    static java.text.DateFormat k(java.util.Locale locale) {
        return i(2, locale);
    }

    static java.text.DateFormat l(java.util.Locale locale) {
        java.text.SimpleDateFormat simpleDateFormat = (java.text.SimpleDateFormat) k(locale);
        simpleDateFormat.applyPattern(w(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    static android.icu.text.DateFormat m(java.util.Locale locale) {
        return d("MMMMEEEEd", locale);
    }

    static com.google.android.material.datepicker.u n() {
        com.google.android.material.datepicker.u uVar = (com.google.android.material.datepicker.u) f20420a.get();
        return uVar == null ? com.google.android.material.datepicker.u.c() : uVar;
    }

    private static java.util.TimeZone o() {
        return j$.util.DesugarTimeZone.getTimeZone("UTC");
    }

    static java.util.Calendar p() {
        java.util.Calendar a9 = n().a();
        a9.set(11, 0);
        a9.set(12, 0);
        a9.set(13, 0);
        a9.set(14, 0);
        a9.setTimeZone(o());
        return a9;
    }

    private static android.icu.util.TimeZone q() {
        android.icu.util.TimeZone timeZone;
        timeZone = android.icu.util.TimeZone.getTimeZone("UTC");
        return timeZone;
    }

    static java.util.Calendar r() {
        return s(null);
    }

    static java.util.Calendar s(java.util.Calendar calendar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance(o());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    static android.icu.text.DateFormat t(java.util.Locale locale) {
        return d("yMMMd", locale);
    }

    static android.icu.text.DateFormat u(java.util.Locale locale) {
        return d("yMMMM", locale);
    }

    static android.icu.text.DateFormat v(java.util.Locale locale) {
        return d("yMMMMEEEEd", locale);
    }

    private static java.lang.String w(java.lang.String str) {
        int b9 = b(str, "yY", 1, 0);
        if (b9 >= str.length()) {
            return str;
        }
        java.lang.String str2 = "EMd";
        int b10 = b(str, "EMd", 1, b9);
        if (b10 < str.length()) {
            str2 = "EMd,";
        }
        return str.replace(str.substring(b(str, str2, -1, b9) + 1, b10), " ").trim();
    }
}
