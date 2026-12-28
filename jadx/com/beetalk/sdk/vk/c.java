package com.beetalk.sdk.vk;

import com.beetalk.sdk.vk.b;
import com.vk.id.refresh.VKIDRefreshTokenFail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {
    public static final boolean a(c1.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Exception u5 = iVar.u();
        return (u5 instanceof b.AbstractC0168b.c) && (((b.AbstractC0168b.c) u5).b() instanceof VKIDRefreshTokenFail.FailedApiCall);
    }
}
