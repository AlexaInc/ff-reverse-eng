package j$.time.format;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class B {

    /* renamed from: a, reason: collision with root package name */
    public static final j$.util.concurrent.ConcurrentHashMap f25056a = new j$.util.concurrent.ConcurrentHashMap(16, 0.75f, 2);

    /* renamed from: b, reason: collision with root package name */
    public static final j$.time.format.z f25057b = new j$.time.format.z();

    /* renamed from: c, reason: collision with root package name */
    public static final j$.time.format.B f25058c = new j$.time.format.B();

    public java.lang.String c(j$.time.temporal.q qVar, long j9, j$.time.format.G g9, java.util.Locale locale) {
        java.lang.Object a9 = a(qVar, locale);
        if (a9 instanceof j$.time.format.A) {
            return ((j$.time.format.A) a9).a(j9, g9);
        }
        return null;
    }

    public java.lang.String b(j$.time.chrono.m mVar, j$.time.temporal.q qVar, long j9, j$.time.format.G g9, java.util.Locale locale) {
        if (mVar == j$.time.chrono.t.f25033c || !(qVar instanceof j$.time.temporal.a)) {
            return c(qVar, j9, g9, locale);
        }
        return null;
    }

    public java.util.Iterator e(j$.time.temporal.q qVar, j$.time.format.G g9, java.util.Locale locale) {
        java.util.List list;
        java.lang.Object a9 = a(qVar, locale);
        if (!(a9 instanceof j$.time.format.A) || (list = (java.util.List) ((j$.time.format.A) a9).f25055b.get(g9)) == null) {
            return null;
        }
        return list.iterator();
    }

    public java.util.Iterator d(j$.time.chrono.m mVar, j$.time.temporal.q qVar, j$.time.format.G g9, java.util.Locale locale) {
        if (mVar == j$.time.chrono.t.f25033c || !(qVar instanceof j$.time.temporal.a)) {
            return e(qVar, g9, locale);
        }
        return null;
    }

    public static java.lang.Object a(j$.time.temporal.q qVar, java.util.Locale locale) {
        java.lang.Object obj;
        long j9;
        java.lang.String substring;
        java.util.AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new java.util.AbstractMap.SimpleImmutableEntry(qVar, locale);
        j$.util.concurrent.ConcurrentHashMap concurrentHashMap = f25056a;
        V v9 = concurrentHashMap.get(simpleImmutableEntry);
        if (v9 != 0) {
            return v9;
        }
        java.util.HashMap hashMap = new java.util.HashMap();
        if (qVar == j$.time.temporal.a.ERA) {
            java.text.DateFormatSymbols dateFormatSymbols = java.text.DateFormatSymbols.getInstance(locale);
            java.util.HashMap hashMap2 = new java.util.HashMap();
            java.util.HashMap hashMap3 = new java.util.HashMap();
            java.lang.String[] eras = dateFormatSymbols.getEras();
            for (int i9 = 0; i9 < eras.length; i9++) {
                if (!eras[i9].isEmpty()) {
                    long j10 = i9;
                    hashMap2.put(java.lang.Long.valueOf(j10), eras[i9]);
                    java.lang.Long valueOf = java.lang.Long.valueOf(j10);
                    java.lang.String str = eras[i9];
                    hashMap3.put(valueOf, str.substring(0, java.lang.Character.charCount(str.codePointAt(0))));
                }
            }
            if (!hashMap2.isEmpty()) {
                hashMap.put(j$.time.format.G.FULL, hashMap2);
                hashMap.put(j$.time.format.G.SHORT, hashMap2);
                hashMap.put(j$.time.format.G.NARROW, hashMap3);
            }
            obj = new j$.time.format.A(hashMap);
        } else {
            long j11 = 1;
            if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
                int length = java.text.DateFormatSymbols.getInstance(locale).getMonths().length;
                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
                java.util.LinkedHashMap linkedHashMap3 = new java.util.LinkedHashMap();
                for (long j12 = 1; j12 <= length; j12++) {
                    java.lang.String A9 = j$.com.android.tools.r8.a.A(j12, "LLLL", locale);
                    linkedHashMap.put(java.lang.Long.valueOf(j12), A9);
                    linkedHashMap2.put(java.lang.Long.valueOf(j12), A9.substring(0, java.lang.Character.charCount(A9.codePointAt(0))));
                    linkedHashMap3.put(java.lang.Long.valueOf(j12), j$.com.android.tools.r8.a.A(j12, "LLL", locale));
                }
                if (length > 0) {
                    hashMap.put(j$.time.format.G.FULL_STANDALONE, linkedHashMap);
                    hashMap.put(j$.time.format.G.NARROW_STANDALONE, linkedHashMap2);
                    hashMap.put(j$.time.format.G.SHORT_STANDALONE, linkedHashMap3);
                    hashMap.put(j$.time.format.G.FULL, linkedHashMap);
                    hashMap.put(j$.time.format.G.NARROW, linkedHashMap2);
                    hashMap.put(j$.time.format.G.SHORT, linkedHashMap3);
                }
                obj = new j$.time.format.A(hashMap);
            } else if (qVar == j$.time.temporal.a.DAY_OF_WEEK) {
                int length2 = java.text.DateFormatSymbols.getInstance(locale).getWeekdays().length;
                java.util.LinkedHashMap linkedHashMap4 = new java.util.LinkedHashMap();
                java.util.LinkedHashMap linkedHashMap5 = new java.util.LinkedHashMap();
                java.util.LinkedHashMap linkedHashMap6 = new java.util.LinkedHashMap();
                boolean z9 = locale == java.util.Locale.SIMPLIFIED_CHINESE || locale == java.util.Locale.TRADITIONAL_CHINESE;
                long j13 = 1;
                while (j13 <= length2) {
                    java.lang.String z10 = j$.com.android.tools.r8.a.z(j13, "cccc", locale);
                    linkedHashMap4.put(java.lang.Long.valueOf(j13), z10);
                    java.lang.Long valueOf2 = java.lang.Long.valueOf(j13);
                    if (!z9) {
                        j9 = j11;
                        substring = z10.substring(0, java.lang.Character.charCount(z10.codePointAt(0)));
                    } else {
                        j9 = j11;
                        substring = new java.lang.StringBuilder().appendCodePoint(z10.codePointBefore(z10.length())).toString();
                    }
                    linkedHashMap5.put(valueOf2, substring);
                    linkedHashMap6.put(java.lang.Long.valueOf(j13), j$.com.android.tools.r8.a.z(j13, "ccc", locale));
                    j13 += j9;
                    j11 = j9;
                }
                if (length2 > 0) {
                    hashMap.put(j$.time.format.G.FULL_STANDALONE, linkedHashMap4);
                    hashMap.put(j$.time.format.G.NARROW_STANDALONE, linkedHashMap5);
                    hashMap.put(j$.time.format.G.SHORT_STANDALONE, linkedHashMap6);
                    hashMap.put(j$.time.format.G.FULL, linkedHashMap4);
                    hashMap.put(j$.time.format.G.NARROW, linkedHashMap5);
                    hashMap.put(j$.time.format.G.SHORT, linkedHashMap6);
                }
                obj = new j$.time.format.A(hashMap);
            } else if (qVar == j$.time.temporal.a.AMPM_OF_DAY) {
                java.text.DateFormatSymbols dateFormatSymbols2 = java.text.DateFormatSymbols.getInstance(locale);
                java.util.HashMap hashMap4 = new java.util.HashMap();
                java.util.HashMap hashMap5 = new java.util.HashMap();
                java.lang.String[] amPmStrings = dateFormatSymbols2.getAmPmStrings();
                for (int i10 = 0; i10 < amPmStrings.length; i10++) {
                    if (!amPmStrings[i10].isEmpty()) {
                        long j14 = i10;
                        hashMap4.put(java.lang.Long.valueOf(j14), amPmStrings[i10]);
                        java.lang.Long valueOf3 = java.lang.Long.valueOf(j14);
                        java.lang.String str2 = amPmStrings[i10];
                        hashMap5.put(valueOf3, str2.substring(0, java.lang.Character.charCount(str2.codePointAt(0))));
                    }
                }
                if (!hashMap4.isEmpty()) {
                    hashMap.put(j$.time.format.G.FULL, hashMap4);
                    hashMap.put(j$.time.format.G.SHORT, hashMap4);
                    hashMap.put(j$.time.format.G.NARROW, hashMap5);
                }
                obj = new j$.time.format.A(hashMap);
            } else {
                obj = "";
            }
        }
        concurrentHashMap.putIfAbsent(simpleImmutableEntry, obj);
        return concurrentHashMap.get(simpleImmutableEntry);
    }
}
