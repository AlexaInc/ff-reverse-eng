package com.appff.haptic;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f9879a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9880b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f9881c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9882d;

    c(FFHapticUtils fFHapticUtils, int i5, int i6, int i7) {
        this.f9882d = fFHapticUtils;
        this.f9879a = i5;
        this.f9880b = i6;
        this.f9881c = i7;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f9882d.mContext;
        com.appff.haptic.base.d.a(context).a(this.f9879a, this.f9880b, this.f9881c);
    }
}
