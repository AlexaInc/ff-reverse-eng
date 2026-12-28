package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.s1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractRunnableC1424s1 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final long f17961a;

    /* renamed from: b, reason: collision with root package name */
    final long f17962b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f17963c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17964d;

    AbstractRunnableC1424s1(com.google.android.gms.internal.measurement.zzff zzffVar, boolean z9) {
        this.f17964d = zzffVar;
        this.f17961a = zzffVar.f18047b.a();
        this.f17962b = zzffVar.f18047b.c();
        this.f17963c = z9;
    }

    abstract void a();

    protected void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z9;
        z9 = this.f17964d.f18052g;
        if (z9) {
            b();
            return;
        }
        try {
            a();
        } catch (java.lang.Exception e9) {
            this.f17964d.q(e9, false, this.f17963c);
            b();
        }
    }
}
