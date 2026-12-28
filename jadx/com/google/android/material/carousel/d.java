package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private float f17188a;

    /* renamed from: b, reason: collision with root package name */
    private float f17189b;

    static int[] a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            iArr2[i5] = iArr[i5] * 2;
        }
        return iArr2;
    }

    static float b(float f5, float f6, float f7) {
        return 1.0f - ((f5 - f7) / (f6 - f7));
    }

    public float c() {
        return this.f17189b;
    }

    public float d() {
        return this.f17188a;
    }

    void e(Context context) {
        float f5 = this.f17188a;
        if (f5 <= 0.0f) {
            f5 = e.h(context);
        }
        this.f17188a = f5;
        float f6 = this.f17189b;
        if (f6 <= 0.0f) {
            f6 = e.g(context);
        }
        this.f17189b = f6;
    }

    boolean f() {
        return true;
    }

    abstract f g(b bVar, View view);

    abstract boolean h(b bVar, int i5);
}
