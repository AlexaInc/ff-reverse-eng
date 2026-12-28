package com.google.android.material.bottomsheet;

import W.C0373k0;
import W.C0398x0;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class a extends C0373k0.b {

    /* renamed from: c, reason: collision with root package name */
    private final View f17090c;

    /* renamed from: d, reason: collision with root package name */
    private int f17091d;

    /* renamed from: e, reason: collision with root package name */
    private int f17092e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f17093f;

    public a(View view) {
        super(0);
        this.f17093f = new int[2];
        this.f17090c = view;
    }

    @Override // W.C0373k0.b
    public void b(C0373k0 c0373k0) {
        this.f17090c.setTranslationY(0.0f);
    }

    @Override // W.C0373k0.b
    public void c(C0373k0 c0373k0) {
        this.f17090c.getLocationOnScreen(this.f17093f);
        this.f17091d = this.f17093f[1];
    }

    @Override // W.C0373k0.b
    public C0398x0 d(C0398x0 c0398x0, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((C0373k0) it.next()).c() & C0398x0.o.a()) != 0) {
                this.f17090c.setTranslationY(AbstractC2500a.c(this.f17092e, 0, r0.b()));
                break;
            }
        }
        return c0398x0;
    }

    @Override // W.C0373k0.b
    public C0373k0.a e(C0373k0 c0373k0, C0373k0.a aVar) {
        this.f17090c.getLocationOnScreen(this.f17093f);
        int i5 = this.f17091d - this.f17093f[1];
        this.f17092e = i5;
        this.f17090c.setTranslationY(i5);
        return aVar;
    }
}
