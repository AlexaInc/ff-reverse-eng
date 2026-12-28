package com.beetalk.sdk.helper;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* renamed from: com.beetalk.sdk.helper.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0707e {
    public final SecretKey a(String str) {
        Intrinsics.checkNotNullParameter(str, "seed");
        return new SecretKeySpec(F.e(str), "AES");
    }
}
