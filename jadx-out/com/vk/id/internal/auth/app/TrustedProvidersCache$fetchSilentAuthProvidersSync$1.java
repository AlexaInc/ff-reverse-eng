package com.vk.id.internal.auth.app;

@x7.InterfaceC3464f(c = "com.vk.id.internal.auth.app.TrustedProvidersCache", f = "TrustedProvidersCache.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED}, m = "fetchSilentAuthProvidersSync")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class TrustedProvidersCache$fetchSilentAuthProvidersSync$1 extends x7.AbstractC3462d {
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.internal.auth.app.TrustedProvidersCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TrustedProvidersCache$fetchSilentAuthProvidersSync$1(com.vk.id.internal.auth.app.TrustedProvidersCache trustedProvidersCache, v7.InterfaceC3351c<? super com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = trustedProvidersCache;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        java.lang.Object fetchSilentAuthProvidersSync;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchSilentAuthProvidersSync = this.this$0.fetchSilentAuthProvidersSync(this);
        return fetchSilentAuthProvidersSync;
    }
}
