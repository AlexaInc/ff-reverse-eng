package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class U0 {

    /* renamed from: a, reason: collision with root package name */
    static final java.nio.charset.Charset f16994a = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: b, reason: collision with root package name */
    private static final java.nio.charset.Charset f16995b = java.nio.charset.Charset.forName("ISO-8859-1");

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f16996c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.nio.ByteBuffer f16997d;

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.A0 f16998e;

    static {
        byte[] bArr = new byte[0];
        f16996c = bArr;
        f16997d = java.nio.ByteBuffer.wrap(bArr);
        f16998e = com.google.android.gms.internal.drive.A0.a(bArr, 0, bArr.length, false);
    }

    static java.lang.Object a(java.lang.Object obj) {
        obj.getClass();
        return obj;
    }

    static int b(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }

    static java.lang.Object c(java.lang.Object obj, java.lang.Object obj2) {
        return ((com.google.android.gms.internal.drive.InterfaceC1238q1) obj).d().m((com.google.android.gms.internal.drive.InterfaceC1238q1) obj2).o();
    }

    static java.lang.Object d(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException(str);
    }

    public static boolean e(byte[] bArr) {
        return com.google.android.gms.internal.drive.c2.g(bArr);
    }

    public static int f(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    public static java.lang.String g(byte[] bArr) {
        return new java.lang.String(bArr, f16994a);
    }

    static boolean h(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1) {
        return false;
    }

    public static int i(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }
}
