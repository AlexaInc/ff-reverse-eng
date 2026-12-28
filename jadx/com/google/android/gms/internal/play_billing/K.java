package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class K {

    /* renamed from: a, reason: collision with root package name */
    private final Object f15230a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f15231b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f15232c;

    K(Object obj, Object obj2, Object obj3) {
        this.f15230a = obj;
        this.f15231b = obj2;
        this.f15232c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f15232c;
        Object obj2 = this.f15231b;
        Object obj3 = this.f15230a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + "=" + String.valueOf(obj2) + " and " + String.valueOf(obj3) + "=" + String.valueOf(obj));
    }
}
