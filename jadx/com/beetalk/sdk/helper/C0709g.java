package com.beetalk.sdk.helper;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* renamed from: com.beetalk.sdk.helper.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0709g extends AbstractC0707e {

    /* renamed from: a, reason: collision with root package name */
    public static final C0709g f10282a = new C0709g();

    private C0709g() {
    }

    public byte[] b(SecretKey secretKey, byte[] bArr) {
        Intrinsics.checkNotNullParameter(secretKey, "key");
        Intrinsics.checkNotNullParameter(bArr, "ciphertext");
        if (bArr.length <= 12) {
            return null;
        }
        return c(secretKey, kotlin.collections.j.m(bArr, 0, 12), kotlin.collections.j.m(bArr, 12, bArr.length));
    }

    public final byte[] c(SecretKey secretKey, byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(secretKey, "key");
        Intrinsics.checkNotNullParameter(bArr, "iv");
        Intrinsics.checkNotNullParameter(bArr2, "ciphertext");
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArr));
            return cipher.doFinal(bArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    public byte[] d(SecretKey secretKey, byte[] bArr) {
        Intrinsics.checkNotNullParameter(secretKey, "key");
        Intrinsics.checkNotNullParameter(bArr, "plaintext");
        try {
            byte[] bArr2 = new byte[12];
            new SecureRandom().nextBytes(bArr2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey, new GCMParameterSpec(128, bArr2));
            byte[] doFinal = cipher.doFinal(bArr);
            Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
            return kotlin.collections.j.q(bArr2, doFinal);
        } catch (Exception unused) {
            return null;
        }
    }
}
