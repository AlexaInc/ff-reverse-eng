package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f21500a = java.nio.charset.Charset.forName("UTF-8");

    public static java.lang.Integer a() {
        if (b()) {
            return com.google.crypto.tink.internal.a.a();
        }
        return null;
    }

    public static boolean b() {
        return j$.util.Objects.equals(java.lang.System.getProperty("java.vendor"), "The Android Project");
    }

    public static int c() {
        java.security.SecureRandom secureRandom = new java.security.SecureRandom();
        byte[] bArr = new byte[4];
        int i9 = 0;
        while (i9 == 0) {
            secureRandom.nextBytes(bArr);
            i9 = ((bArr[0] & Byte.MAX_VALUE) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i9;
    }

    private static final byte d(char c9) {
        if (c9 >= '!' && c9 <= '~') {
            return (byte) c9;
        }
        throw new com.google.crypto.tink.internal.s("Not a printable ASCII character: " + c9);
    }

    public static final n5.C3016a e(java.lang.String str) {
        byte[] bArr = new byte[str.length()];
        for (int i9 = 0; i9 < str.length(); i9++) {
            bArr[i9] = d(str.charAt(i9));
        }
        return n5.C3016a.a(bArr);
    }
}
