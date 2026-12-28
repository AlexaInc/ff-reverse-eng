package com.beetalk.sdk.networking.interceptor;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements Z7.w {

    /* renamed from: a, reason: collision with root package name */
    private final com.beetalk.sdk.networking.interceptor.e f13451a;

    public a(@org.jetbrains.annotations.NotNull com.beetalk.sdk.networking.interceptor.e signatureProvider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signatureProvider, "signatureProvider");
        this.f13451a = signatureProvider;
    }

    @Override // Z7.w
    public Z7.D intercept(Z7.w.a chain) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chain, "chain");
        Z7.B request = chain.request();
        java.lang.String a9 = this.f13451a.a(request);
        return chain.b(request.i().e("Authorization", "Signature " + a9).b());
    }
}
