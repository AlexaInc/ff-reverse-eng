package com.google.android.gms.measurement.internal;

import java.util.EnumMap;

/* renamed from: com.google.android.gms.measurement.internal.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1330m {

    /* renamed from: a, reason: collision with root package name */
    private final EnumMap f16428a;

    C1330m() {
        this.f16428a = new EnumMap(r4.I.class);
    }

    public static C1330m b(String str) {
        EnumMap enumMap = new EnumMap(r4.I.class);
        if (str.length() >= r4.I.values().length) {
            int i5 = 0;
            if (str.charAt(0) == '1') {
                r4.I[] values = r4.I.values();
                int length = values.length;
                int i6 = 1;
                while (i5 < length) {
                    enumMap.put((EnumMap) values[i5], (r4.I) EnumC1323l.b(str.charAt(i6)));
                    i5++;
                    i6++;
                }
                return new C1330m(enumMap);
            }
        }
        return new C1330m();
    }

    public final EnumC1323l a(r4.I i5) {
        EnumC1323l enumC1323l = (EnumC1323l) this.f16428a.get(i5);
        return enumC1323l == null ? EnumC1323l.UNSET : enumC1323l;
    }

    public final void c(r4.I i5, int i6) {
        EnumC1323l enumC1323l = EnumC1323l.UNSET;
        if (i6 != -30) {
            if (i6 != -20) {
                if (i6 == -10) {
                    enumC1323l = EnumC1323l.MANIFEST;
                } else if (i6 != 0) {
                    if (i6 == 30) {
                        enumC1323l = EnumC1323l.INITIALIZATION;
                    }
                }
            }
            enumC1323l = EnumC1323l.API;
        } else {
            enumC1323l = EnumC1323l.TCF;
        }
        this.f16428a.put((EnumMap) i5, (r4.I) enumC1323l);
    }

    public final void d(r4.I i5, EnumC1323l enumC1323l) {
        this.f16428a.put((EnumMap) i5, (r4.I) enumC1323l);
    }

    public final String toString() {
        char c5;
        StringBuilder sb = new StringBuilder("1");
        for (r4.I i5 : r4.I.values()) {
            EnumC1323l enumC1323l = (EnumC1323l) this.f16428a.get(i5);
            if (enumC1323l == null) {
                enumC1323l = EnumC1323l.UNSET;
            }
            c5 = enumC1323l.f16411a;
            sb.append(c5);
        }
        return sb.toString();
    }

    private C1330m(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(r4.I.class);
        this.f16428a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
