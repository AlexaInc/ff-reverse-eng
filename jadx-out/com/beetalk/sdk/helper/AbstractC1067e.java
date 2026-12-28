package com.beetalk.sdk.helper;

@kotlin.Metadata
/* renamed from: com.beetalk.sdk.helper.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1067e {
    public final javax.crypto.SecretKey a(java.lang.String seed) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(seed, "seed");
        return new javax.crypto.spec.SecretKeySpec(com.beetalk.sdk.helper.F.e(seed), "AES");
    }
}
