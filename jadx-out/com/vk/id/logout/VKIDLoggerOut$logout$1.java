package com.vk.id.logout;

@x7.InterfaceC3464f(c = "com.vk.id.logout.VKIDLoggerOut", f = "VKIDLoggerOut.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF, 32, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK}, m = "logout")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class VKIDLoggerOut$logout$1 extends x7.AbstractC3462d {
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.logout.VKIDLoggerOut this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VKIDLoggerOut$logout$1(com.vk.id.logout.VKIDLoggerOut vKIDLoggerOut, v7.InterfaceC3351c<? super com.vk.id.logout.VKIDLoggerOut$logout$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = vKIDLoggerOut;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.logout(null, null, false, null, this);
    }
}
