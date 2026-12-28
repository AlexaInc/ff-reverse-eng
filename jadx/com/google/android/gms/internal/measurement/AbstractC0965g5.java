package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.measurement.g5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0965g5 {

    /* renamed from: a, reason: collision with root package name */
    static final Charset f14633a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f14634b;

    static {
        Charset.forName("US-ASCII");
        f14633a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f14634b = bArr;
        ByteBuffer.wrap(bArr);
        int i5 = H4.f14283a;
        try {
            new F4(bArr, 0, 0, false, null).c(0);
        } catch (C0983i5 e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public static int a(boolean z5) {
        return z5 ? 1231 : 1237;
    }

    static int b(int i5, byte[] bArr, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            i5 = (i5 * 31) + bArr[i8];
        }
        return i5;
    }

    static Object c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }
}
