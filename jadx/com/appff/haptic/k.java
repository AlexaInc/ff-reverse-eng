package com.appff.haptic;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f9915a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9916b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9917c;

    k(FFHapticUtils fFHapticUtils, int i5, int i6) {
        this.f9917c = fFHapticUtils;
        this.f9915a = i5;
        this.f9916b = i6;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f9917c.mContext;
        com.appff.haptic.base.d.a(context).a(this.f9915a, this.f9916b, 0);
    }
}
