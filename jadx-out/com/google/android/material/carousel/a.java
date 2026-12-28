package com.google.android.material.carousel;

/* loaded from: /home/user/ff_apk/classes.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    final int f20260a;

    /* renamed from: b, reason: collision with root package name */
    float f20261b;

    /* renamed from: c, reason: collision with root package name */
    int f20262c;

    /* renamed from: d, reason: collision with root package name */
    int f20263d;

    /* renamed from: e, reason: collision with root package name */
    float f20264e;

    /* renamed from: f, reason: collision with root package name */
    float f20265f;

    /* renamed from: g, reason: collision with root package name */
    final int f20266g;

    /* renamed from: h, reason: collision with root package name */
    final float f20267h;

    a(int i9, float f9, float f10, float f11, int i10, float f12, int i11, float f13, int i12, float f14) {
        this.f20260a = i9;
        this.f20261b = P.a.a(f9, f10, f11);
        this.f20262c = i10;
        this.f20264e = f12;
        this.f20263d = i11;
        this.f20265f = f13;
        this.f20266g = i12;
        d(f14, f10, f11, f13);
        this.f20267h = b(f13);
    }

    private float a(float f9, int i9, float f10, int i10, int i11) {
        if (i9 <= 0) {
            f10 = 0.0f;
        }
        float f11 = i10 / 2.0f;
        return (f9 - ((i9 + f11) * f10)) / (i11 + f11);
    }

    private float b(float f9) {
        if (g()) {
            return java.lang.Math.abs(f9 - this.f20265f) * this.f20260a;
        }
        return Float.MAX_VALUE;
    }

    static com.google.android.material.carousel.a c(float f9, float f10, float f11, float f12, int[] iArr, float f13, int[] iArr2, float f14, int[] iArr3) {
        com.google.android.material.carousel.a aVar = null;
        int i9 = 1;
        for (int i10 : iArr3) {
            int length = iArr2.length;
            int i11 = 0;
            while (i11 < length) {
                int i12 = iArr2[i11];
                int length2 = iArr.length;
                int i13 = 0;
                while (i13 < length2) {
                    int i14 = length;
                    int i15 = i11;
                    int i16 = i9;
                    int i17 = length2;
                    int i18 = i13;
                    com.google.android.material.carousel.a aVar2 = new com.google.android.material.carousel.a(i16, f10, f11, f12, iArr[i13], f13, i12, f14, i10, f9);
                    if (aVar == null || aVar2.f20267h < aVar.f20267h) {
                        if (aVar2.f20267h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i19 = i16 + 1;
                    i13 = i18 + 1;
                    i11 = i15;
                    i9 = i19;
                    length = i14;
                    length2 = i17;
                }
                i11++;
                i9 = i9;
                length = length;
            }
        }
        return aVar;
    }

    private void d(float f9, float f10, float f11, float f12) {
        float f13 = f9 - f();
        int i9 = this.f20262c;
        if (i9 > 0 && f13 > 0.0f) {
            float f14 = this.f20261b;
            this.f20261b = f14 + java.lang.Math.min(f13 / i9, f11 - f14);
        } else if (i9 > 0 && f13 < 0.0f) {
            float f15 = this.f20261b;
            this.f20261b = f15 + java.lang.Math.max(f13 / i9, f10 - f15);
        }
        int i10 = this.f20262c;
        float f16 = i10 > 0 ? this.f20261b : 0.0f;
        this.f20261b = f16;
        float a9 = a(f9, i10, f16, this.f20263d, this.f20266g);
        this.f20265f = a9;
        float f17 = (this.f20261b + a9) / 2.0f;
        this.f20264e = f17;
        int i11 = this.f20263d;
        if (i11 <= 0 || a9 == f12) {
            return;
        }
        float f18 = (f12 - a9) * this.f20266g;
        float min = java.lang.Math.min(java.lang.Math.abs(f18), f17 * 0.1f * i11);
        if (f18 > 0.0f) {
            this.f20264e -= min / this.f20263d;
            this.f20265f += min / this.f20266g;
        } else {
            this.f20264e += min / this.f20263d;
            this.f20265f -= min / this.f20266g;
        }
    }

    private float f() {
        return (this.f20265f * this.f20266g) + (this.f20264e * this.f20263d) + (this.f20261b * this.f20262c);
    }

    private boolean g() {
        int i9 = this.f20266g;
        if (i9 <= 0 || this.f20262c <= 0 || this.f20263d <= 0) {
            return i9 <= 0 || this.f20262c <= 0 || this.f20265f > this.f20261b;
        }
        float f9 = this.f20265f;
        float f10 = this.f20264e;
        return f9 > f10 && f10 > this.f20261b;
    }

    int e() {
        return this.f20262c + this.f20263d + this.f20266g;
    }

    public java.lang.String toString() {
        return "Arrangement [priority=" + this.f20260a + ", smallCount=" + this.f20262c + ", smallSize=" + this.f20261b + ", mediumCount=" + this.f20263d + ", mediumSize=" + this.f20264e + ", largeCount=" + this.f20266g + ", largeSize=" + this.f20265f + ", cost=" + this.f20267h + "]";
    }
}
