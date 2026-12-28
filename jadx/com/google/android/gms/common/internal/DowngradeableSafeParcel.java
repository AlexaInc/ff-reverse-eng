package com.google.android.gms.common.internal;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: b, reason: collision with root package name */
    private static final Object f12823b = new Object();

    /* renamed from: a, reason: collision with root package name */
    private boolean f12824a = false;

    protected static boolean I2(String str) {
        synchronized (f12823b) {
        }
        return true;
    }

    protected static Integer J2() {
        synchronized (f12823b) {
        }
        return null;
    }

    protected boolean K2() {
        return this.f12824a;
    }
}
