package b2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final b2.i f11932a = new b2.i();

    private i() {
    }

    public static final void a(b2.C0891a x9, b2.C0891a b9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(b9, "b");
        int b10 = x9.b(0);
        int b11 = x9.b(1);
        int b12 = x9.b(2);
        float[] a9 = x9.a();
        float[] a10 = b9.a();
        for (int i9 = 0; i9 < b10; i9++) {
            for (int i10 = 0; i10 < b11; i10++) {
                for (int i11 = 0; i11 < b12; i11++) {
                    int i12 = (i9 * b11 * b12) + (i10 * b12) + i11;
                    a9[i12] = a9[i12] + a10[i11];
                }
            }
        }
    }

    public static final b2.C0891a b(b2.C0891a[] tensors) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tensors, "tensors");
        int b9 = tensors[0].b(0);
        int i9 = 0;
        for (b2.C0891a c0891a : tensors) {
            i9 += c0891a.b(1);
        }
        b2.C0891a c0891a2 = new b2.C0891a(new int[]{b9, i9});
        float[] a9 = c0891a2.a();
        for (int i10 = 0; i10 < b9; i10++) {
            int i11 = i10 * i9;
            int length = tensors.length;
            for (int i12 = 0; i12 < length; i12++) {
                float[] a10 = tensors[i12].a();
                int b10 = tensors[i12].b(1);
                java.lang.System.arraycopy(a10, i10 * b10, a9, i11, b10);
                i11 += b10;
            }
        }
        return c0891a2;
    }

    public static final b2.C0891a c(b2.C0891a x9, b2.C0891a w9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(w9, "w");
        int i9 = 0;
        int b9 = x9.b(0);
        int b10 = x9.b(1);
        int b11 = x9.b(2);
        int b12 = w9.b(0);
        int i10 = (b10 - b12) + 1;
        int b13 = w9.b(2);
        b2.C0891a c0891a = new b2.C0891a(new int[]{b9, i10, b13});
        float[] a9 = x9.a();
        float[] a10 = c0891a.a();
        float[] a11 = w9.a();
        int i11 = 0;
        while (i11 < b9) {
            int i12 = 0;
            while (i12 < b13) {
                int i13 = 0;
                while (i13 < i10) {
                    float f9 = 0.0f;
                    int i14 = 0;
                    while (i14 < b12) {
                        while (i9 < b11) {
                            f9 += a9[(b10 * b11 * i11) + ((i14 + i13) * b11) + i9] * a11[(((i14 * b11) + i9) * b13) + i12];
                            i9++;
                        }
                        i14++;
                        i9 = 0;
                    }
                    a10[(i10 * b13 * i11) + (i13 * b13) + i12] = f9;
                    i13++;
                    i9 = 0;
                }
                i12++;
                i9 = 0;
            }
            i11++;
            i9 = 0;
        }
        return c0891a;
    }

    public static final b2.C0891a d(b2.C0891a x9, b2.C0891a w9, b2.C0891a b9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(w9, "w");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(b9, "b");
        int b10 = x9.b(0);
        int b11 = b9.b(0);
        b2.C0891a h9 = h(x9, w9);
        float[] a9 = b9.a();
        float[] a10 = h9.a();
        for (int i9 = 0; i9 < b10; i9++) {
            for (int i10 = 0; i10 < b11; i10++) {
                int i11 = (i9 * b11) + i10;
                a10[i11] = a10[i11] + a9[i10];
            }
        }
        return h9;
    }

    public static final b2.C0891a e(java.lang.String[] texts, int i9, b2.C0891a w9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texts, "texts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(w9, "w");
        int length = texts.length;
        int b9 = w9.b(1);
        b2.C0891a c0891a = new b2.C0891a(new int[]{length, i9, b9});
        float[] a9 = c0891a.a();
        float[] a10 = w9.a();
        for (int i10 = 0; i10 < length; i10++) {
            int[] d9 = b2.j.f11933a.d(texts[i10], i9);
            for (int i11 = 0; i11 < i9; i11++) {
                java.lang.System.arraycopy(a10, d9[i11] * b9, a9, (b9 * i9 * i10) + (b9 * i11), b9);
            }
        }
        return c0891a;
    }

    public static final void f(b2.C0891a x9, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        if (i9 >= x9.c()) {
            return;
        }
        int c9 = x9.c();
        int i10 = 1;
        for (int i11 = i9; i11 < c9; i11++) {
            i10 *= x9.b(i11);
        }
        int[] iArr = new int[i9 + 1];
        for (int i12 = 0; i12 < i9; i12++) {
            iArr[i12] = x9.b(i12);
        }
        iArr[i9] = i10;
        x9.d(iArr);
    }

    public static final b2.C0891a g(b2.C0891a x9, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        int b9 = x9.b(0);
        int b10 = x9.b(1);
        int b11 = x9.b(2);
        int i10 = (b10 - i9) + 1;
        b2.C0891a c0891a = new b2.C0891a(new int[]{b9, i10, b11});
        float[] a9 = x9.a();
        float[] a10 = c0891a.a();
        for (int i11 = 0; i11 < b9; i11++) {
            for (int i12 = 0; i12 < b11; i12++) {
                for (int i13 = 0; i13 < i10; i13++) {
                    int i14 = i13 * b11;
                    int i15 = (i11 * i10 * b11) + i14 + i12;
                    int i16 = (i11 * b10 * b11) + i14 + i12;
                    a10[i15] = Float.MIN_VALUE;
                    for (int i17 = 0; i17 < i9; i17++) {
                        a10[i15] = java.lang.Math.max(a10[i15], a9[i16 + (i17 * b11)]);
                    }
                }
            }
        }
        return c0891a;
    }

    public static final b2.C0891a h(b2.C0891a x9, b2.C0891a w9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(w9, "w");
        int b9 = x9.b(0);
        int b10 = w9.b(0);
        int b11 = w9.b(1);
        b2.C0891a c0891a = new b2.C0891a(new int[]{b9, b11});
        float[] a9 = x9.a();
        float[] a10 = w9.a();
        float[] a11 = c0891a.a();
        for (int i9 = 0; i9 < b9; i9++) {
            for (int i10 = 0; i10 < b11; i10++) {
                int i11 = (i9 * b11) + i10;
                a11[i11] = 0.0f;
                for (int i12 = 0; i12 < b10; i12++) {
                    a11[i11] = a11[i11] + (a9[(i9 * b10) + i12] * a10[(i12 * b11) + i10]);
                }
            }
        }
        return c0891a;
    }

    public static final void i(b2.C0891a x9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        float[] a9 = x9.a();
        int length = a9.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (a9[i9] < 0.0f) {
                a9[i9] = 0.0f;
            }
        }
    }

    public static final void j(b2.C0891a x9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        int b9 = x9.b(0);
        int b10 = x9.b(1);
        float[] a9 = x9.a();
        for (int i9 = 0; i9 < b9; i9++) {
            int i10 = i9 * b10;
            int i11 = i10 + b10;
            float f9 = Float.MIN_VALUE;
            for (int i12 = i10; i12 < i11; i12++) {
                float f10 = a9[i12];
                if (f10 > f9) {
                    f9 = f10;
                }
            }
            float f11 = 0.0f;
            for (int i13 = i10; i13 < i11; i13++) {
                float exp = (float) java.lang.Math.exp(a9[i13] - f9);
                a9[i13] = exp;
                f11 += exp;
            }
            while (i10 < i11) {
                a9[i10] = a9[i10] / f11;
                i10++;
            }
        }
    }

    public static final b2.C0891a k(b2.C0891a x9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        int b9 = x9.b(0);
        int b10 = x9.b(1);
        b2.C0891a c0891a = new b2.C0891a(new int[]{b10, b9});
        float[] a9 = x9.a();
        float[] a10 = c0891a.a();
        for (int i9 = 0; i9 < b9; i9++) {
            for (int i10 = 0; i10 < b10; i10++) {
                a10[(i10 * b9) + i9] = a9[(i9 * b10) + i10];
            }
        }
        return c0891a;
    }

    public static final b2.C0891a l(b2.C0891a x9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x9, "x");
        int b9 = x9.b(0);
        int b10 = x9.b(1);
        int b11 = x9.b(2);
        b2.C0891a c0891a = new b2.C0891a(new int[]{b11, b10, b9});
        float[] a9 = x9.a();
        float[] a10 = c0891a.a();
        for (int i9 = 0; i9 < b9; i9++) {
            for (int i10 = 0; i10 < b10; i10++) {
                for (int i11 = 0; i11 < b11; i11++) {
                    a10[(i11 * b9 * b10) + (i10 * b9) + i9] = a9[(i9 * b10 * b11) + (i10 * b11) + i11];
                }
            }
        }
        return c0891a;
    }
}
