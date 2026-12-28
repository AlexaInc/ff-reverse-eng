package com.vk.id.internal.auth.app;

@x7.InterfaceC3464f(c = "com.vk.id.internal.auth.app.SilentAuthServicesProvider", f = "SilentAuthServicesProvider.kt", l = {19}, m = "getSilentAuthServices")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class SilentAuthServicesProvider$getSilentAuthServices$1 extends x7.AbstractC3462d {
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.internal.auth.app.SilentAuthServicesProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SilentAuthServicesProvider$getSilentAuthServices$1(com.vk.id.internal.auth.app.SilentAuthServicesProvider silentAuthServicesProvider, v7.InterfaceC3351c<? super com.vk.id.internal.auth.app.SilentAuthServicesProvider$getSilentAuthServices$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = silentAuthServicesProvider;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getSilentAuthServices(this);
    }
}
