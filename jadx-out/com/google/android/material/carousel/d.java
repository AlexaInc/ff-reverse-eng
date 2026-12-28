package com.google.android.material.carousel;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private float f20271a;

    /* renamed from: b, reason: collision with root package name */
    private float f20272b;

    static int[] a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i9 = 0; i9 < length; i9++) {
            iArr2[i9] = iArr[i9] * 2;
        }
        return iArr2;
    }

    static float b(float f9, float f10, float f11) {
        return 1.0f - ((f9 - f11) / (f10 - f11));
    }

    public float c() {
        return this.f20272b;
    }

    public float d() {
        return this.f20271a;
    }

    void e(android.content.Context context) {
        float f9 = this.f20271a;
        if (f9 <= 0.0f) {
            f9 = com.google.android.material.carousel.e.h(context);
        }
        this.f20271a = f9;
        float f10 = this.f20272b;
        if (f10 <= 0.0f) {
            f10 = com.google.android.material.carousel.e.g(context);
        }
        this.f20272b = f10;
    }

    boolean f() {
        return true;
    }

    abstract com.google.android.material.carousel.f g(com.google.android.material.carousel.b bVar, android.view.View view);

    abstract boolean h(com.google.android.material.carousel.b bVar, int i9);
}
