package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class K {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f18313a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f18314b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f18315c;

    K(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        this.f18313a = obj;
        this.f18314b = obj2;
        this.f18315c = obj3;
    }

    final java.lang.IllegalArgumentException a() {
        java.lang.Object obj = this.f18315c;
        java.lang.Object obj2 = this.f18314b;
        java.lang.Object obj3 = this.f18313a;
        return new java.lang.IllegalArgumentException("Multiple entries with same key: " + java.lang.String.valueOf(obj3) + "=" + java.lang.String.valueOf(obj2) + " and " + java.lang.String.valueOf(obj3) + "=" + java.lang.String.valueOf(obj));
    }
}
