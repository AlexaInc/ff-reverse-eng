package com.appff.haptic;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ StringBuilder f9895a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9896b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f9897c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9898d;

    g(FFHapticUtils fFHapticUtils, StringBuilder sb, int i5, int i6) {
        this.f9898d = fFHapticUtils;
        this.f9895a = sb;
        this.f9896b = i5;
        this.f9897c = i6;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f9898d.mContext;
        com.appff.haptic.base.d.a(context).a(this.f9895a.toString(), this.f9896b, 0, this.f9897c, 0);
    }
}
