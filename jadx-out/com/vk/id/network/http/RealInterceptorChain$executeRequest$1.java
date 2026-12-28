package com.vk.id.network.http;

@x7.InterfaceC3464f(c = "com.vk.id.network.http.RealInterceptorChain", f = "RealInterceptorChain.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL}, m = "executeRequest$network_release")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class RealInterceptorChain$executeRequest$1 extends x7.AbstractC3462d {
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.network.http.RealInterceptorChain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RealInterceptorChain$executeRequest$1(com.vk.id.network.http.RealInterceptorChain realInterceptorChain, v7.InterfaceC3351c<? super com.vk.id.network.http.RealInterceptorChain$executeRequest$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = realInterceptorChain;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.executeRequest$network_release(null, this);
    }
}
