package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
enum EnumC1323l {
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
    private final char f16411a;

    EnumC1323l(char c5) {
        this.f16411a = c5;
    }

    public static EnumC1323l b(char c5) {
        for (EnumC1323l enumC1323l : values()) {
            if (enumC1323l.f16411a == c5) {
                return enumC1323l;
            }
        }
        return UNSET;
    }
}
