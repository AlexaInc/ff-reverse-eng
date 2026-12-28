package com.google.android.gms.internal.drive;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class U0 {

    /* renamed from: a, reason: collision with root package name */
    static final Charset f13911a = Charset.forName("UTF-8");

    /* renamed from: b, reason: collision with root package name */
    private static final Charset f13912b = Charset.forName("ISO-8859-1");

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f13913c;

    /* renamed from: d, reason: collision with root package name */
    private static final ByteBuffer f13914d;

    /* renamed from: e, reason: collision with root package name */
    private static final A0 f13915e;

    static {
        byte[] bArr = new byte[0];
        f13913c = bArr;
        f13914d = ByteBuffer.wrap(bArr);
        f13915e = A0.a(bArr, 0, bArr.length, false);
    }

    static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    static int b(int i5, byte[] bArr, int i6, int i7) {
        for (int i8 = i6; i8 < i6 + i7; i8++) {
            i5 = (i5 * 31) + bArr[i8];
        }
        return i5;
    }

    static Object c(Object obj, Object obj2) {
        return ((InterfaceC0878q1) obj).d().m((InterfaceC0878q1) obj2).o();
    }

    static Object d(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static boolean e(byte[] bArr) {
        return c2.g(bArr);
    }

    public static int f(boolean z5) {
        return z5 ? 1231 : 1237;
    }

    public static String g(byte[] bArr) {
        return new String(bArr, f13911a);
    }

    static boolean h(InterfaceC0878q1 interfaceC0878q1) {
        return false;
    }

    public static int i(long j5) {
        return (int) (j5 ^ (j5 >>> 32));
    }
}
