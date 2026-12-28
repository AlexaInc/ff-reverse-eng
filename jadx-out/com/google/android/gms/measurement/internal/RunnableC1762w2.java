package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.w2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1762w2 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.InterfaceC1755v2 f19725a;

    /* renamed from: b, reason: collision with root package name */
    private final int f19726b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Throwable f19727c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f19728d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f19729e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Map f19730f;

    /* synthetic */ RunnableC1762w2(java.lang.String str, com.google.android.gms.measurement.internal.InterfaceC1755v2 interfaceC1755v2, int i9, java.lang.Throwable th, byte[] bArr, java.util.Map map, r4.AbstractC3189p abstractC3189p) {
        z3.AbstractC3519k.l(interfaceC1755v2);
        this.f19725a = interfaceC1755v2;
        this.f19726b = i9;
        this.f19727c = th;
        this.f19728d = bArr;
        this.f19729e = str;
        this.f19730f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19725a.a(this.f19729e, this.f19726b, this.f19727c, this.f19728d, this.f19730f);
    }
}
