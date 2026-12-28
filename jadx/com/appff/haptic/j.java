package com.appff.haptic;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f9909a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9910b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f9911c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f9912d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f9913e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9914f;

    j(FFHapticUtils fFHapticUtils, String str, int i5, int i6, int i7, int i8) {
        this.f9914f = fFHapticUtils;
        this.f9909a = str;
        this.f9910b = i5;
        this.f9911c = i6;
        this.f9912d = i7;
        this.f9913e = i8;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f9914f.mContext;
        com.appff.haptic.base.d.a(context).a(this.f9909a, this.f9910b, this.f9911c, this.f9912d, this.f9913e);
    }
}
