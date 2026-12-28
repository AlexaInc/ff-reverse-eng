package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
final class B {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.integrity.B f21250a = this;

    /* renamed from: b, reason: collision with root package name */
    private final V4.o f21251b;

    /* renamed from: c, reason: collision with root package name */
    private final V4.o f21252c;

    /* renamed from: d, reason: collision with root package name */
    private final V4.o f21253d;

    /* renamed from: e, reason: collision with root package name */
    private final V4.o f21254e;

    /* renamed from: f, reason: collision with root package name */
    private final V4.o f21255f;

    /* synthetic */ B(android.content.Context context, com.google.android.play.core.integrity.A a9) {
        com.google.android.play.core.integrity.f fVar;
        com.google.android.play.core.integrity.x xVar;
        com.google.android.play.core.integrity.x xVar2;
        V4.l b9 = V4.m.b(context);
        this.f21251b = b9;
        fVar = com.google.android.play.core.integrity.AbstractC1809e.f21266a;
        V4.o b10 = V4.k.b(fVar);
        this.f21252c = b10;
        xVar = com.google.android.play.core.integrity.w.f21298a;
        com.google.android.play.core.integrity.t tVar = new com.google.android.play.core.integrity.t(b9, xVar);
        this.f21253d = tVar;
        xVar2 = com.google.android.play.core.integrity.w.f21298a;
        V4.o b11 = V4.k.b(new com.google.android.play.core.integrity.m(b9, b10, tVar, xVar2));
        this.f21254e = b11;
        this.f21255f = V4.k.b(new com.google.android.play.core.integrity.C1808d(b11));
    }

    public final com.google.android.play.core.integrity.IntegrityManager a() {
        return (com.google.android.play.core.integrity.IntegrityManager) this.f21255f.a();
    }
}
