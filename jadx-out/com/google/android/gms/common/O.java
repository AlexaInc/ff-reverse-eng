package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
final class O extends com.google.android.gms.common.P {

    /* renamed from: f, reason: collision with root package name */
    private final java.util.concurrent.Callable f15757f;

    /* synthetic */ O(java.util.concurrent.Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.f15757f = callable;
    }

    @Override // com.google.android.gms.common.P
    final java.lang.String a() {
        try {
            return (java.lang.String) this.f15757f.call();
        } catch (java.lang.Exception e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }
}
