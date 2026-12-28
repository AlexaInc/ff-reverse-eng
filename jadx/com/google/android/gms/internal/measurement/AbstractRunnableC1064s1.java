package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.s1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractRunnableC1064s1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final long f14878a;

    /* renamed from: b, reason: collision with root package name */
    final long f14879b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f14880c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzff f14881d;

    AbstractRunnableC1064s1(zzff zzffVar, boolean z5) {
        this.f14881d = zzffVar;
        this.f14878a = zzffVar.f14964b.a();
        this.f14879b = zzffVar.f14964b.c();
        this.f14880c = z5;
    }

    abstract void a();

    protected void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        z5 = this.f14881d.f14969g;
        if (z5) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e5) {
            this.f14881d.q(e5, false, this.f14880c);
            b();
        }
    }
}
