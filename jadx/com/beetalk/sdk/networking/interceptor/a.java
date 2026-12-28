package com.beetalk.sdk.networking.interceptor;

import Z7.B;
import Z7.D;
import Z7.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements w {

    /* renamed from: a, reason: collision with root package name */
    private final e f10368a;

    public a(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "signatureProvider");
        this.f10368a = eVar;
    }

    public D intercept(w.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        B request = aVar.request();
        String a5 = this.f10368a.a(request);
        return aVar.b(request.i().e("Authorization", "Signature " + a5).b());
    }
}
