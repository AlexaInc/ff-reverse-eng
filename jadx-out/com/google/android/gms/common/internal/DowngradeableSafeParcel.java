package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class DowngradeableSafeParcel extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f15906b = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    private boolean f15907a = false;

    protected static boolean I2(java.lang.String str) {
        synchronized (f15906b) {
        }
        return true;
    }

    protected static java.lang.Integer J2() {
        synchronized (f15906b) {
        }
        return null;
    }

    protected boolean K2() {
        return this.f15907a;
    }
}
