package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class R3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15913a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15914b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f15915c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f15916d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f15917e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ boolean f15918f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f15919g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f15920h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ C1342n4 f15921i;

    R3(C1342n4 c1342n4, String str, String str2, long j5, Bundle bundle, boolean z5, boolean z6, boolean z7, String str3) {
        this.f15913a = str;
        this.f15914b = str2;
        this.f15915c = j5;
        this.f15916d = bundle;
        this.f15917e = z5;
        this.f15918f = z6;
        this.f15919g = z7;
        this.f15920h = str3;
        this.f15921i = c1342n4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15921i.H(this.f15913a, this.f15914b, this.f15915c, this.f15916d, this.f15917e, this.f15918f, this.f15919g, this.f15920h);
    }
}
