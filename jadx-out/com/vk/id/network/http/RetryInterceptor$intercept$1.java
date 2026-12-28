package com.vk.id.network.http;

@x7.InterfaceC3464f(c = "com.vk.id.network.http.RetryInterceptor", f = "RetryInterceptor.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP, 50, 72}, m = "intercept")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class RetryInterceptor$intercept$1 extends x7.AbstractC3462d {
    int I$0;
    int I$1;
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.network.http.RetryInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RetryInterceptor$intercept$1(com.vk.id.network.http.RetryInterceptor retryInterceptor, v7.InterfaceC3351c<? super com.vk.id.network.http.RetryInterceptor$intercept$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = retryInterceptor;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.intercept(null, this);
    }
}
