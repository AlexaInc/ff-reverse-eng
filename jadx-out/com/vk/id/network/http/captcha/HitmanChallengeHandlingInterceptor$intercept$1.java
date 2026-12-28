package com.vk.id.network.http.captcha;

@x7.InterfaceC3464f(c = "com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor", f = "HitmanChallengeHandlingInterceptor.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK}, m = "intercept")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class HitmanChallengeHandlingInterceptor$intercept$1 extends x7.AbstractC3462d {
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HitmanChallengeHandlingInterceptor$intercept$1(com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor hitmanChallengeHandlingInterceptor, v7.InterfaceC3351c<? super com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$intercept$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = hitmanChallengeHandlingInterceptor;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.intercept(null, this);
    }
}
