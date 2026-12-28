package com.google.android.material.drawable;

import android.graphics.drawable.Drawable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h extends p.c {

    /* renamed from: b, reason: collision with root package name */
    private final int f17532b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17533c;

    public h(Drawable drawable, int i5, int i6) {
        super(drawable);
        this.f17532b = i5;
        this.f17533c = i6;
    }

    @Override // p.c, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f17533c;
    }

    @Override // p.c, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f17532b;
    }
}
