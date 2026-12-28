package com.appff.haptic;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f9905a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9906b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f9907c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9908d;

    i(FFHapticUtils fFHapticUtils, String str, int i5, int i6) {
        this.f9908d = fFHapticUtils;
        this.f9905a = str;
        this.f9906b = i5;
        this.f9907c = i6;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f9908d.mContext;
        com.appff.haptic.base.d.a(context).a(this.f9905a, this.f9906b, 0, this.f9907c, 0);
    }
}
