package com.vk.id.tracking.tracer;

@kotlin.Metadata
@x7.InterfaceC3464f(c = "com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1", f = "TrackingDeps.kt", l = {com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON, 29}, m = "runReportingCrashesSuspend")
/* loaded from: /home/user/ff_apk/classes3.dex */
final class TrackingDeps$crashReporter$1$runReportingCrashesSuspend$1<T> extends x7.AbstractC3462d {
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TrackingDeps$crashReporter$1$runReportingCrashesSuspend$1(com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1 trackingDeps$crashReporter$1, v7.InterfaceC3351c<? super com.vk.id.tracking.tracer.TrackingDeps$crashReporter$1$runReportingCrashesSuspend$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = trackingDeps$crashReporter$1;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(java.lang.Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runReportingCrashesSuspend(null, null, this);
    }
}
