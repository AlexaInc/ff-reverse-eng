package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f13393a = "0123456789ABCDEF".toCharArray();

    public static java.lang.String a(byte[] bArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(bArr.length * 2);
        for (byte b9 : bArr) {
            char[] cArr = f13393a;
            sb.append(cArr[(b9 >> 4) & 15]);
            sb.append(cArr[b9 & 15]);
        }
        return sb.toString();
    }
}
