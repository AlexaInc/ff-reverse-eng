package com.vk.id.network.http;

@x7.InterfaceC3464f(c = "com.vk.id.network.http.RealInternalVKIDCall", f = "RealInternalVKIDCall.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF}, m = "execute-IoAF18A")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class RealInternalVKIDCall$execute$1 extends x7.AbstractC3462d {
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.network.http.RealInternalVKIDCall<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RealInternalVKIDCall$execute$1(com.vk.id.network.http.RealInternalVKIDCall<T> realInternalVKIDCall, v7.InterfaceC3351c<? super com.vk.id.network.http.RealInternalVKIDCall$execute$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = realInternalVKIDCall;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        java.lang.Object mo5executeIoAF18A = this.this$0.mo5executeIoAF18A(this);
        return mo5executeIoAF18A == w7.b.e() ? mo5executeIoAF18A : s7.C3243p.a(mo5executeIoAF18A);
    }
}
