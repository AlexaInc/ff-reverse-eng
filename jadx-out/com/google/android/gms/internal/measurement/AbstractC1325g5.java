package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1325g5 {

    /* renamed from: a, reason: collision with root package name */
    static final java.nio.charset.Charset f17716a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f17717b;

    static {
        java.nio.charset.Charset.forName("US-ASCII");
        f17716a = java.nio.charset.Charset.forName("UTF-8");
        java.nio.charset.Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f17717b = bArr;
        java.nio.ByteBuffer.wrap(bArr);
        int i9 = com.google.android.gms.internal.measurement.H4.f17366a;
        try {
            new com.google.android.gms.internal.measurement.F4(bArr, 0, 0, false, null).c(0);
        } catch (com.google.android.gms.internal.measurement.C1343i5 e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public static int a(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    static int b(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }

    static java.lang.Object c(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException("messageType");
    }
}
