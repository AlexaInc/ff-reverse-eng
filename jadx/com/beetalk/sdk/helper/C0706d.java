package com.beetalk.sdk.helper;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* renamed from: com.beetalk.sdk.helper.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0706d extends AbstractC0707e {

    /* renamed from: a, reason: collision with root package name */
    public static final C0706d f10279a = new C0706d();

    /* renamed from: b, reason: collision with root package name */
    private static final IvParameterSpec f10280b = new IvParameterSpec(new byte[16]);

    private C0706d() {
    }

    public byte[] b(SecretKey secretKey, byte[] bArr) {
        Intrinsics.checkNotNullParameter(secretKey, "key");
        Intrinsics.checkNotNullParameter(bArr, "ciphertext");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKey, f10280b);
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public byte[] c(SecretKey secretKey, byte[] bArr) {
        Intrinsics.checkNotNullParameter(secretKey, "key");
        Intrinsics.checkNotNullParameter(bArr, "plaintext");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKey, f10280b);
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
