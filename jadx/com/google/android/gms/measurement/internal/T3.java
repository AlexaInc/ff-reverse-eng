package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15943a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15944b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f15945c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f15946d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1342n4 f15947e;

    T3(C1342n4 c1342n4, String str, String str2, Object obj, long j5) {
        this.f15943a = str;
        this.f15944b = str2;
        this.f15945c = obj;
        this.f15946d = j5;
        this.f15947e = c1342n4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15947e.b0(this.f15943a, this.f15944b, this.f15945c, this.f15946d);
    }
}
