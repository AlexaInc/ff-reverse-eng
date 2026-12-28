package com.vk.id.network.http.captcha;

@x7.InterfaceC3464f(c = "com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor", f = "HitmanChallengeHandlingInterceptor.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP}, m = "passCaptchaAndGetToken")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class HitmanChallengeHandlingInterceptor$passCaptchaAndGetToken$1 extends x7.AbstractC3462d {
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HitmanChallengeHandlingInterceptor$passCaptchaAndGetToken$1(com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor hitmanChallengeHandlingInterceptor, v7.InterfaceC3351c<? super com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$passCaptchaAndGetToken$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = hitmanChallengeHandlingInterceptor;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        java.lang.Object passCaptchaAndGetToken;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        passCaptchaAndGetToken = this.this$0.passCaptchaAndGetToken(null, null, this);
        return passCaptchaAndGetToken;
    }
}
