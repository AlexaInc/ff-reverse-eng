package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f16120a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f16121b = 0;

    public static byte[] a(android.content.Context context, java.lang.String str) {
        java.security.MessageDigest b9;
        android.content.pm.PackageInfo e9 = I3.e.a(context).e(str, 64);
        android.content.pm.Signature[] signatureArr = e9.signatures;
        if (signatureArr == null || signatureArr.length != 1 || (b9 = b("SHA1")) == null) {
            return null;
        }
        return b9.digest(e9.signatures[0].toByteArray());
    }

    public static java.security.MessageDigest b(java.lang.String str) {
        java.security.MessageDigest messageDigest;
        for (int i9 = 0; i9 < 2; i9++) {
            try {
                messageDigest = java.security.MessageDigest.getInstance(str);
            } catch (java.security.NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }
}
