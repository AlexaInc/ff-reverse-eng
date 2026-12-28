package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B {

    /* renamed from: a, reason: collision with root package name */
    private final B f18167a = this;

    /* renamed from: b, reason: collision with root package name */
    private final V4.o f18168b;

    /* renamed from: c, reason: collision with root package name */
    private final V4.o f18169c;

    /* renamed from: d, reason: collision with root package name */
    private final V4.o f18170d;

    /* renamed from: e, reason: collision with root package name */
    private final V4.o f18171e;

    /* renamed from: f, reason: collision with root package name */
    private final V4.o f18172f;

    /* synthetic */ B(Context context, A a5) {
        f fVar;
        x xVar;
        x xVar2;
        V4.l b5 = V4.m.b(context);
        this.f18168b = b5;
        fVar = AbstractC1449e.f18183a;
        V4.o b6 = V4.k.b(fVar);
        this.f18169c = b6;
        xVar = w.f18215a;
        t tVar = new t(b5, xVar);
        this.f18170d = tVar;
        xVar2 = w.f18215a;
        V4.o b7 = V4.k.b(new m(b5, b6, tVar, xVar2));
        this.f18171e = b7;
        this.f18172f = V4.k.b(new C1448d(b7));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f18172f.a();
    }
}
