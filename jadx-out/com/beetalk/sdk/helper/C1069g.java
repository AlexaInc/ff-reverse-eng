package com.beetalk.sdk.helper;

@kotlin.Metadata
/* renamed from: com.beetalk.sdk.helper.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1069g extends com.beetalk.sdk.helper.AbstractC1067e {

    /* renamed from: a, reason: collision with root package name */
    public static final com.beetalk.sdk.helper.C1069g f13365a = new com.beetalk.sdk.helper.C1069g();

    private C1069g() {
    }

    public byte[] b(javax.crypto.SecretKey key, byte[] ciphertext) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ciphertext, "ciphertext");
        if (ciphertext.length <= 12) {
            return null;
        }
        return c(key, kotlin.collections.AbstractC2701j.m(ciphertext, 0, 12), kotlin.collections.AbstractC2701j.m(ciphertext, 12, ciphertext.length));
    }

    public final byte[] c(javax.crypto.SecretKey key, byte[] iv, byte[] ciphertext) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iv, "iv");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ciphertext, "ciphertext");
        try {
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, key, new javax.crypto.spec.GCMParameterSpec(128, iv));
            return cipher.doFinal(ciphertext);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public byte[] d(javax.crypto.SecretKey key, byte[] plaintext) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        try {
            byte[] bArr = new byte[12];
            new java.security.SecureRandom().nextBytes(bArr);
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, key, new javax.crypto.spec.GCMParameterSpec(128, bArr));
            byte[] doFinal = cipher.doFinal(plaintext);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
            return kotlin.collections.AbstractC2701j.q(bArr, doFinal);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
