package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import w4.AbstractC2443a;

/* renamed from: com.google.android.material.datepicker.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1432b {

    /* renamed from: a, reason: collision with root package name */
    final C1431a f17400a;

    /* renamed from: b, reason: collision with root package name */
    final C1431a f17401b;

    /* renamed from: c, reason: collision with root package name */
    final C1431a f17402c;

    /* renamed from: d, reason: collision with root package name */
    final C1431a f17403d;

    /* renamed from: e, reason: collision with root package name */
    final C1431a f17404e;

    /* renamed from: f, reason: collision with root package name */
    final C1431a f17405f;

    /* renamed from: g, reason: collision with root package name */
    final C1431a f17406g;

    /* renamed from: h, reason: collision with root package name */
    final Paint f17407h;

    C1432b(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(J4.b.d(context, AbstractC2443a.f23325v, l.class.getCanonicalName()), w4.j.f23608N2);
        this.f17400a = C1431a.a(context, obtainStyledAttributes.getResourceId(w4.j.f23632R2, 0));
        this.f17406g = C1431a.a(context, obtainStyledAttributes.getResourceId(w4.j.f23620P2, 0));
        this.f17401b = C1431a.a(context, obtainStyledAttributes.getResourceId(w4.j.f23626Q2, 0));
        this.f17402c = C1431a.a(context, obtainStyledAttributes.getResourceId(w4.j.f23638S2, 0));
        ColorStateList a5 = J4.c.a(context, obtainStyledAttributes, w4.j.f23644T2);
        this.f17403d = C1431a.a(context, obtainStyledAttributes.getResourceId(w4.j.f23656V2, 0));
        this.f17404e = C1431a.a(context, obtainStyledAttributes.getResourceId(w4.j.f23650U2, 0));
        this.f17405f = C1431a.a(context, obtainStyledAttributes.getResourceId(w4.j.f23662W2, 0));
        Paint paint = new Paint();
        this.f17407h = paint;
        paint.setColor(a5.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
