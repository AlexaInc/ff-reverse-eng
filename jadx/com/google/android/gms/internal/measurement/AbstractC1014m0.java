package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.google.android.gms.internal.measurement.m0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1014m0 {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f14718a = new C1005l0();

    public static SharedPreferences a(Context context, String str, int i5, AbstractC0960g0 abstractC0960g0) {
        AbstractC0906a0.a();
        SharedPreferencesC0996k0 sharedPreferencesC0996k0 = str.equals("") ? new SharedPreferencesC0996k0() : null;
        if (sharedPreferencesC0996k0 != null) {
            return sharedPreferencesC0996k0;
        }
        ThreadLocal threadLocal = f14718a;
        X4.h.d(((Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            threadLocal.set(Boolean.TRUE);
            return sharedPreferences;
        } catch (Throwable th) {
            f14718a.set(Boolean.TRUE);
            throw th;
        }
    }
}
