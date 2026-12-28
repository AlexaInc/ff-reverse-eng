package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1690m {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.EnumMap f19511a;

    C1690m() {
        this.f19511a = new java.util.EnumMap(r4.I.class);
    }

    public static com.google.android.gms.measurement.internal.C1690m b(java.lang.String str) {
        java.util.EnumMap enumMap = new java.util.EnumMap(r4.I.class);
        if (str.length() >= r4.I.values().length) {
            int i9 = 0;
            if (str.charAt(0) == '1') {
                r4.I[] values = r4.I.values();
                int length = values.length;
                int i10 = 1;
                while (i9 < length) {
                    enumMap.put((java.util.EnumMap) values[i9], (r4.I) com.google.android.gms.measurement.internal.EnumC1683l.b(str.charAt(i10)));
                    i9++;
                    i10++;
                }
                return new com.google.android.gms.measurement.internal.C1690m(enumMap);
            }
        }
        return new com.google.android.gms.measurement.internal.C1690m();
    }

    public final com.google.android.gms.measurement.internal.EnumC1683l a(r4.I i9) {
        com.google.android.gms.measurement.internal.EnumC1683l enumC1683l = (com.google.android.gms.measurement.internal.EnumC1683l) this.f19511a.get(i9);
        return enumC1683l == null ? com.google.android.gms.measurement.internal.EnumC1683l.UNSET : enumC1683l;
    }

    public final void c(r4.I i9, int i10) {
        com.google.android.gms.measurement.internal.EnumC1683l enumC1683l = com.google.android.gms.measurement.internal.EnumC1683l.UNSET;
        if (i10 != -30) {
            if (i10 != -20) {
                if (i10 == -10) {
                    enumC1683l = com.google.android.gms.measurement.internal.EnumC1683l.MANIFEST;
                } else if (i10 != 0) {
                    if (i10 == 30) {
                        enumC1683l = com.google.android.gms.measurement.internal.EnumC1683l.INITIALIZATION;
                    }
                }
            }
            enumC1683l = com.google.android.gms.measurement.internal.EnumC1683l.API;
        } else {
            enumC1683l = com.google.android.gms.measurement.internal.EnumC1683l.TCF;
        }
        this.f19511a.put((java.util.EnumMap) i9, (r4.I) enumC1683l);
    }

    public final void d(r4.I i9, com.google.android.gms.measurement.internal.EnumC1683l enumC1683l) {
        this.f19511a.put((java.util.EnumMap) i9, (r4.I) enumC1683l);
    }

    public final java.lang.String toString() {
        char c9;
        java.lang.StringBuilder sb = new java.lang.StringBuilder("1");
        for (r4.I i9 : r4.I.values()) {
            com.google.android.gms.measurement.internal.EnumC1683l enumC1683l = (com.google.android.gms.measurement.internal.EnumC1683l) this.f19511a.get(i9);
            if (enumC1683l == null) {
                enumC1683l = com.google.android.gms.measurement.internal.EnumC1683l.UNSET;
            }
            c9 = enumC1683l.f19494a;
            sb.append(c9);
        }
        return sb.toString();
    }

    private C1690m(java.util.EnumMap enumMap) {
        java.util.EnumMap enumMap2 = new java.util.EnumMap(r4.I.class);
        this.f19511a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
