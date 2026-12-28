package com.google.android.material.carousel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    final int f17177a;

    /* renamed from: b, reason: collision with root package name */
    float f17178b;

    /* renamed from: c, reason: collision with root package name */
    int f17179c;

    /* renamed from: d, reason: collision with root package name */
    int f17180d;

    /* renamed from: e, reason: collision with root package name */
    float f17181e;

    /* renamed from: f, reason: collision with root package name */
    float f17182f;

    /* renamed from: g, reason: collision with root package name */
    final int f17183g;

    /* renamed from: h, reason: collision with root package name */
    final float f17184h;

    a(int i5, float f5, float f6, float f7, int i6, float f8, int i7, float f9, int i8, float f10) {
        this.f17177a = i5;
        this.f17178b = P.a.a(f5, f6, f7);
        this.f17179c = i6;
        this.f17181e = f8;
        this.f17180d = i7;
        this.f17182f = f9;
        this.f17183g = i8;
        d(f10, f6, f7, f9);
        this.f17184h = b(f9);
    }

    private float a(float f5, int i5, float f6, int i6, int i7) {
        if (i5 <= 0) {
            f6 = 0.0f;
        }
        float f7 = i6 / 2.0f;
        return (f5 - ((i5 + f7) * f6)) / (i7 + f7);
    }

    private float b(float f5) {
        if (g()) {
            return Math.abs(f5 - this.f17182f) * this.f17177a;
        }
        return Float.MAX_VALUE;
    }

    static a c(float f5, float f6, float f7, float f8, int[] iArr, float f9, int[] iArr2, float f10, int[] iArr3) {
        a aVar = null;
        int i5 = 1;
        for (int i6 : iArr3) {
            int length = iArr2.length;
            int i7 = 0;
            while (i7 < length) {
                int i8 = iArr2[i7];
                int length2 = iArr.length;
                int i9 = 0;
                while (i9 < length2) {
                    int i10 = length;
                    int i11 = i7;
                    int i12 = i5;
                    int i13 = length2;
                    int i14 = i9;
                    a aVar2 = new a(i12, f6, f7, f8, iArr[i9], f9, i8, f10, i6, f5);
                    if (aVar == null || aVar2.f17184h < aVar.f17184h) {
                        if (aVar2.f17184h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i15 = i12 + 1;
                    i9 = i14 + 1;
                    i7 = i11;
                    i5 = i15;
                    length = i10;
                    length2 = i13;
                }
                i7++;
                i5 = i5;
                length = length;
            }
        }
        return aVar;
    }

    private void d(float f5, float f6, float f7, float f8) {
        float f9 = f5 - f();
        int i5 = this.f17179c;
        if (i5 > 0 && f9 > 0.0f) {
            float f10 = this.f17178b;
            this.f17178b = f10 + Math.min(f9 / i5, f7 - f10);
        } else if (i5 > 0 && f9 < 0.0f) {
            float f11 = this.f17178b;
            this.f17178b = f11 + Math.max(f9 / i5, f6 - f11);
        }
        int i6 = this.f17179c;
        float f12 = i6 > 0 ? this.f17178b : 0.0f;
        this.f17178b = f12;
        float a5 = a(f5, i6, f12, this.f17180d, this.f17183g);
        this.f17182f = a5;
        float f13 = (this.f17178b + a5) / 2.0f;
        this.f17181e = f13;
        int i7 = this.f17180d;
        if (i7 <= 0 || a5 == f8) {
            return;
        }
        float f14 = (f8 - a5) * this.f17183g;
        float min = Math.min(Math.abs(f14), f13 * 0.1f * i7);
        if (f14 > 0.0f) {
            this.f17181e -= min / this.f17180d;
            this.f17182f += min / this.f17183g;
        } else {
            this.f17181e += min / this.f17180d;
            this.f17182f -= min / this.f17183g;
        }
    }

    private float f() {
        return (this.f17182f * this.f17183g) + (this.f17181e * this.f17180d) + (this.f17178b * this.f17179c);
    }

    private boolean g() {
        int i5 = this.f17183g;
        if (i5 <= 0 || this.f17179c <= 0 || this.f17180d <= 0) {
            return i5 <= 0 || this.f17179c <= 0 || this.f17182f > this.f17178b;
        }
        float f5 = this.f17182f;
        float f6 = this.f17181e;
        return f5 > f6 && f6 > this.f17178b;
    }

    int e() {
        return this.f17179c + this.f17180d + this.f17183g;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f17177a + ", smallCount=" + this.f17179c + ", smallSize=" + this.f17178b + ", mediumCount=" + this.f17180d + ", mediumSize=" + this.f17181e + ", largeCount=" + this.f17183g + ", largeSize=" + this.f17182f + ", cost=" + this.f17184h + "]";
    }
}
