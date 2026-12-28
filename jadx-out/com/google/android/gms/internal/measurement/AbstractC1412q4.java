package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.q4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1412q4 implements com.google.android.gms.internal.measurement.InterfaceC1468x5 {
    protected int zza = 0;

    protected static void f(java.lang.Iterable iterable, java.util.List list) {
        com.google.android.gms.internal.measurement.AbstractC1404p4.j(iterable, list);
    }

    abstract int e(com.google.android.gms.internal.measurement.I5 i52);

    public final byte[] g() {
        try {
            int c9 = c();
            byte[] bArr = new byte[c9];
            int i9 = com.google.android.gms.internal.measurement.L4.f17402d;
            com.google.android.gms.internal.measurement.I4 i42 = new com.google.android.gms.internal.measurement.I4(bArr, 0, c9);
            b(i42);
            i42.b();
            return bArr;
        } catch (java.io.IOException e9) {
            throw new java.lang.RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e9);
        }
    }
}
