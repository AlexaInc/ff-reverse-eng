package com.vk.id.fetchuser;

@x7.InterfaceC3464f(c = "com.vk.id.fetchuser.VKIDUserInfoFetcher", f = "VKIDUserInfoFetcher.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON, 26, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK}, m = "fetch")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class VKIDUserInfoFetcher$fetch$1 extends x7.AbstractC3462d {
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.fetchuser.VKIDUserInfoFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VKIDUserInfoFetcher$fetch$1(com.vk.id.fetchuser.VKIDUserInfoFetcher vKIDUserInfoFetcher, v7.InterfaceC3351c<? super com.vk.id.fetchuser.VKIDUserInfoFetcher$fetch$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = vKIDUserInfoFetcher;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetch(null, null, null, this);
    }
}
