package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f16128a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f16129b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static java.lang.String a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i9 = 0;
        for (byte b9 : bArr) {
            char[] cArr2 = f16129b;
            cArr[i9] = cArr2[(b9 & 255) >>> 4];
            cArr[i9 + 1] = cArr2[b9 & 15];
            i9 += 2;
        }
        return new java.lang.String(cArr);
    }

    public static java.lang.String b(byte[] bArr, boolean z9) {
        int length = bArr.length;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length + length);
        for (int i9 = 0; i9 < length && (!z9 || i9 != length - 1 || (bArr[i9] & 255) != 0); i9++) {
            char[] cArr = f16128a;
            sb.append(cArr[(bArr[i9] & 240) >>> 4]);
            sb.append(cArr[bArr[i9] & 15]);
        }
        return sb.toString();
    }
}
