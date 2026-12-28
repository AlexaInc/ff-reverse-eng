package com.beetalk.sdk.helper;

@kotlin.Metadata
/* renamed from: com.beetalk.sdk.helper.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1066d extends com.beetalk.sdk.helper.AbstractC1067e {

    /* renamed from: a, reason: collision with root package name */
    public static final com.beetalk.sdk.helper.C1066d f13362a = new com.beetalk.sdk.helper.C1066d();

    /* renamed from: b, reason: collision with root package name */
    private static final javax.crypto.spec.IvParameterSpec f13363b = new javax.crypto.spec.IvParameterSpec(new byte[16]);

    private C1066d() {
    }

    public byte[] b(javax.crypto.SecretKey key, byte[] ciphertext) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ciphertext, "ciphertext");
        try {
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, key, f13363b);
            return cipher.doFinal(ciphertext);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public byte[] c(javax.crypto.SecretKey key, byte[] plaintext) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        try {
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, key, f13363b);
            return cipher.doFinal(plaintext);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
