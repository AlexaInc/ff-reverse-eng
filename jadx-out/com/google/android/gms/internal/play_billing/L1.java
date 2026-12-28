package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class L1 {

    /* renamed from: a, reason: collision with root package name */
    static final java.nio.charset.Charset f18323a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f18324b;

    static {
        java.nio.charset.Charset.forName("US-ASCII");
        f18323a = java.nio.charset.Charset.forName("UTF-8");
        java.nio.charset.Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f18324b = bArr;
        java.nio.ByteBuffer.wrap(bArr);
        int i9 = com.google.android.gms.internal.play_billing.AbstractC1553n1.f18617a;
        try {
            new com.google.android.gms.internal.play_billing.C1543l1(bArr, 0, 0, false, null).c(0);
        } catch (com.google.android.gms.internal.play_billing.N1 e9) {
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
