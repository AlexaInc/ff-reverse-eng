package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f10310a = "0123456789ABCDEF".toCharArray();

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b5 : bArr) {
            char[] cArr = f10310a;
            sb.append(cArr[(b5 >> 4) & 15]);
            sb.append(cArr[b5 & 15]);
        }
        return sb.toString();
    }
}
