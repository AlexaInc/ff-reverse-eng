package com.appff.haptic;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f9883a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9884b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9885c;

    d(FFHapticUtils fFHapticUtils, int i5, int i6) {
        this.f9885c = fFHapticUtils;
        this.f9883a = i5;
        this.f9884b = i6;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f9885c.mContext;
        com.appff.haptic.base.d.a(context).b(this.f9883a, this.f9884b);
    }
}
