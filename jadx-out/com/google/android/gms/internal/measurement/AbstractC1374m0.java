package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1374m0 {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.ThreadLocal f17801a = new com.google.android.gms.internal.measurement.C1365l0();

    public static android.content.SharedPreferences a(android.content.Context context, java.lang.String str, int i9, com.google.android.gms.internal.measurement.AbstractC1320g0 abstractC1320g0) {
        com.google.android.gms.internal.measurement.AbstractC1266a0.a();
        com.google.android.gms.internal.measurement.SharedPreferencesC1356k0 sharedPreferencesC1356k0 = str.equals("") ? new com.google.android.gms.internal.measurement.SharedPreferencesC1356k0() : null;
        if (sharedPreferencesC1356k0 != null) {
            return sharedPreferencesC1356k0;
        }
        java.lang.ThreadLocal threadLocal = f17801a;
        X4.h.d(((java.lang.Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(java.lang.Boolean.FALSE);
        try {
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            threadLocal.set(java.lang.Boolean.TRUE);
            return sharedPreferences;
        } catch (java.lang.Throwable th) {
            f17801a.set(java.lang.Boolean.TRUE);
            throw th;
        }
    }
}
