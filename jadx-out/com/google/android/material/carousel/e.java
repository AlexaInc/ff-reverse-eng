package com.google.android.material.carousel;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class e {
    static float a(float f9, float f10, int i9) {
        return f9 + (java.lang.Math.max(0, i9 - 1) * f10);
    }

    static float b(float f9, float f10, int i9) {
        return i9 > 0 ? f9 + (f10 / 2.0f) : f9;
    }

    static com.google.android.material.carousel.f c(android.content.Context context, float f9, float f10, com.google.android.material.carousel.a aVar) {
        float f11;
        float f12;
        float min = java.lang.Math.min(f(context) + f9, aVar.f20265f);
        float f13 = min / 2.0f;
        float f14 = 0.0f - f13;
        float b9 = b(0.0f, aVar.f20261b, aVar.f20262c);
        float j9 = j(0.0f, a(b9, aVar.f20261b, (int) java.lang.Math.floor(aVar.f20262c / 2.0f)), aVar.f20261b, aVar.f20262c);
        float b10 = b(j9, aVar.f20264e, aVar.f20263d);
        float j10 = j(j9, a(b10, aVar.f20264e, (int) java.lang.Math.floor(aVar.f20263d / 2.0f)), aVar.f20264e, aVar.f20263d);
        float b11 = b(j10, aVar.f20265f, aVar.f20266g);
        float j11 = j(j10, a(b11, aVar.f20265f, aVar.f20266g), aVar.f20265f, aVar.f20266g);
        float b12 = b(j11, aVar.f20264e, aVar.f20263d);
        float b13 = b(j(j11, a(b12, aVar.f20264e, (int) java.lang.Math.ceil(aVar.f20263d / 2.0f)), aVar.f20264e, aVar.f20263d), aVar.f20261b, aVar.f20262c);
        float f15 = f13 + f10;
        float b14 = com.google.android.material.carousel.d.b(min, aVar.f20265f, f9);
        float b15 = com.google.android.material.carousel.d.b(aVar.f20261b, aVar.f20265f, f9);
        float b16 = com.google.android.material.carousel.d.b(aVar.f20264e, aVar.f20265f, f9);
        com.google.android.material.carousel.f.b a9 = new com.google.android.material.carousel.f.b(aVar.f20265f, f10).a(f14, b14, min);
        if (aVar.f20262c > 0) {
            f11 = f15;
            f12 = 2.0f;
            a9.g(b9, b15, aVar.f20261b, (int) java.lang.Math.floor(r7 / 2.0f));
        } else {
            f11 = f15;
            f12 = 2.0f;
        }
        if (aVar.f20263d > 0) {
            a9.g(b10, b16, aVar.f20264e, (int) java.lang.Math.floor(r4 / f12));
        }
        a9.h(b11, 0.0f, aVar.f20265f, aVar.f20266g, true);
        if (aVar.f20263d > 0) {
            a9.g(b12, b16, aVar.f20264e, (int) java.lang.Math.ceil(r4 / f12));
        }
        if (aVar.f20262c > 0) {
            a9.g(b13, b15, aVar.f20261b, (int) java.lang.Math.ceil(r0 / f12));
        }
        a9.a(f11, b14, min);
        return a9.i();
    }

    static com.google.android.material.carousel.f d(android.content.Context context, float f9, float f10, com.google.android.material.carousel.a aVar, int i9) {
        return i9 == 1 ? c(context, f9, f10, aVar) : e(context, f9, f10, aVar);
    }

    static com.google.android.material.carousel.f e(android.content.Context context, float f9, float f10, com.google.android.material.carousel.a aVar) {
        float min = java.lang.Math.min(f(context) + f9, aVar.f20265f);
        float f11 = min / 2.0f;
        float f12 = 0.0f - f11;
        float b9 = b(0.0f, aVar.f20265f, aVar.f20266g);
        float j9 = j(0.0f, a(b9, aVar.f20265f, aVar.f20266g), aVar.f20265f, aVar.f20266g);
        float b10 = b(j9, aVar.f20264e, aVar.f20263d);
        float b11 = b(j(j9, b10, aVar.f20264e, aVar.f20263d), aVar.f20261b, aVar.f20262c);
        float f13 = f11 + f10;
        float b12 = com.google.android.material.carousel.d.b(min, aVar.f20265f, f9);
        float b13 = com.google.android.material.carousel.d.b(aVar.f20261b, aVar.f20265f, f9);
        float b14 = com.google.android.material.carousel.d.b(aVar.f20264e, aVar.f20265f, f9);
        com.google.android.material.carousel.f.b h9 = new com.google.android.material.carousel.f.b(aVar.f20265f, f10).a(f12, b12, min).h(b9, 0.0f, aVar.f20265f, aVar.f20266g, true);
        if (aVar.f20263d > 0) {
            h9.b(b10, b14, aVar.f20264e);
        }
        int i9 = aVar.f20262c;
        if (i9 > 0) {
            h9.g(b11, b13, aVar.f20261b, i9);
        }
        h9.a(f13, b12, min);
        return h9.i();
    }

    static float f(android.content.Context context) {
        return context.getResources().getDimension(w4.AbstractC3367c.f31291o);
    }

    static float g(android.content.Context context) {
        return context.getResources().getDimension(w4.AbstractC3367c.f31292p);
    }

    static float h(android.content.Context context) {
        return context.getResources().getDimension(w4.AbstractC3367c.f31293q);
    }

    static int i(int[] iArr) {
        int i9 = Integer.MIN_VALUE;
        for (int i10 : iArr) {
            if (i10 > i9) {
                i9 = i10;
            }
        }
        return i9;
    }

    static float j(float f9, float f10, float f11, int i9) {
        return i9 > 0 ? f10 + (f11 / 2.0f) : f9;
    }
}
