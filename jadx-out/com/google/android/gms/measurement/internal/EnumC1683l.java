package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
enum EnumC1683l {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');


    /* renamed from: a, reason: collision with root package name */
    private final char f19494a;

    EnumC1683l(char c9) {
        this.f19494a = c9;
    }

    public static com.google.android.gms.measurement.internal.EnumC1683l b(char c9) {
        for (com.google.android.gms.measurement.internal.EnumC1683l enumC1683l : values()) {
            if (enumC1683l.f19494a == c9) {
                return enumC1683l;
            }
        }
        return UNSET;
    }
}
