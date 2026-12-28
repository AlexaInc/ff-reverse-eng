package com.vk.id.analytics.stat;

@x7.InterfaceC3464f(c = "com.vk.id.analytics.stat.StatTracker", f = "StatTracker.kt", l = {108}, m = "sendEvents")
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class StatTracker$sendEvents$1 extends x7.AbstractC3462d {
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.vk.id.analytics.stat.StatTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatTracker$sendEvents$1(com.vk.id.analytics.stat.StatTracker statTracker, v7.InterfaceC3351c<? super com.vk.id.analytics.stat.StatTracker$sendEvents$1> interfaceC3351c) {
        super(interfaceC3351c);
        this.this$0 = statTracker;
    }

    @Override // x7.AbstractC3459a
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object obj) {
        java.lang.Object sendEvents;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        sendEvents = this.this$0.sendEvents(null, null, null, this);
        return sendEvents;
    }
}
