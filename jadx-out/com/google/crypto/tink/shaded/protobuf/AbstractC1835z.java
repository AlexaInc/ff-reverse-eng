package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1835z {

    /* renamed from: a, reason: collision with root package name */
    static final java.nio.charset.Charset f21797a = java.nio.charset.Charset.forName("US-ASCII");

    /* renamed from: b, reason: collision with root package name */
    static final java.nio.charset.Charset f21798b = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: c, reason: collision with root package name */
    static final java.nio.charset.Charset f21799c = java.nio.charset.Charset.forName("ISO-8859-1");

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f21800d;

    /* renamed from: e, reason: collision with root package name */
    public static final java.nio.ByteBuffer f21801e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.AbstractC1819i f21802f;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.z$a */
    public interface a {
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.z$b */
    public interface b {
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.z$c */
    public interface c {
        boolean isInRange(int i9);
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.z$d */
    public interface d extends java.util.List, java.util.RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d mutableCopyWithCapacity(int i9);
    }

    static {
        byte[] bArr = new byte[0];
        f21800d = bArr;
        f21801e = java.nio.ByteBuffer.wrap(bArr);
        f21802f = com.google.crypto.tink.shaded.protobuf.AbstractC1819i.h(bArr);
    }

    static java.lang.Object a(java.lang.Object obj) {
        obj.getClass();
        return obj;
    }

    static java.lang.Object b(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException(str);
    }

    public static int c(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i9, int i10) {
        int h9 = h(i10, bArr, i9, i10);
        if (h9 == 0) {
            return 1;
        }
        return h9;
    }

    public static int f(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }

    public static boolean g(byte[] bArr) {
        return com.google.crypto.tink.shaded.protobuf.p0.m(bArr);
    }

    static int h(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }

    public static java.lang.String i(byte[] bArr) {
        return new java.lang.String(bArr, f21798b);
    }
}
