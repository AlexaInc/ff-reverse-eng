package com.appsflyer;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f9920a;

    public /* synthetic */ g(Function1 function1) {
        this.f9920a = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AFLogger.getMediationNetwork(this.f9920a);
    }
}
