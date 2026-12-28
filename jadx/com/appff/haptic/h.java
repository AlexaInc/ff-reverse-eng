package com.appff.haptic;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ StringBuilder f9899a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9900b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f9901c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f9902d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f9903e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9904f;

    h(FFHapticUtils fFHapticUtils, StringBuilder sb, int i5, int i6, int i7, int i8) {
        this.f9904f = fFHapticUtils;
        this.f9899a = sb;
        this.f9900b = i5;
        this.f9901c = i6;
        this.f9902d = i7;
        this.f9903e = i8;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f9904f.mContext;
        com.appff.haptic.base.d.a(context).a(this.f9899a.toString(), this.f9900b, this.f9901c, this.f9902d, this.f9903e);
    }
}
