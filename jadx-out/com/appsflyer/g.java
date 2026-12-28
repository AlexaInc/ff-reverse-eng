package com.appsflyer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final /* synthetic */ class g implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f13003a;

    public /* synthetic */ g(kotlin.jvm.functions.Function1 function1) {
        this.f13003a = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.appsflyer.AFLogger.getMediationNetwork(this.f13003a);
    }
}
