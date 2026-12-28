package b2;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f8966a = new i();

    private i() {
    }

    public static final void a(C0553a c0553a, C0553a c0553a2) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        Intrinsics.checkNotNullParameter(c0553a2, "b");
        int b5 = c0553a.b(0);
        int b6 = c0553a.b(1);
        int b7 = c0553a.b(2);
        float[] a5 = c0553a.a();
        float[] a6 = c0553a2.a();
        for (int i5 = 0; i5 < b5; i5++) {
            for (int i6 = 0; i6 < b6; i6++) {
                for (int i7 = 0; i7 < b7; i7++) {
                    int i8 = (i5 * b6 * b7) + (i6 * b7) + i7;
                    a5[i8] = a5[i8] + a6[i7];
                }
            }
        }
    }

    public static final C0553a b(C0553a[] c0553aArr) {
        Intrinsics.checkNotNullParameter(c0553aArr, "tensors");
        int b5 = c0553aArr[0].b(0);
        int i5 = 0;
        for (C0553a c0553a : c0553aArr) {
            i5 += c0553a.b(1);
        }
        C0553a c0553a2 = new C0553a(new int[]{b5, i5});
        float[] a5 = c0553a2.a();
        for (int i6 = 0; i6 < b5; i6++) {
            int i7 = i6 * i5;
            int length = c0553aArr.length;
            for (int i8 = 0; i8 < length; i8++) {
                float[] a6 = c0553aArr[i8].a();
                int b6 = c0553aArr[i8].b(1);
                System.arraycopy(a6, i6 * b6, a5, i7, b6);
                i7 += b6;
            }
        }
        return c0553a2;
    }

    public static final C0553a c(C0553a c0553a, C0553a c0553a2) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        Intrinsics.checkNotNullParameter(c0553a2, "w");
        int i5 = 0;
        int b5 = c0553a.b(0);
        int b6 = c0553a.b(1);
        int b7 = c0553a.b(2);
        int b8 = c0553a2.b(0);
        int i6 = (b6 - b8) + 1;
        int b9 = c0553a2.b(2);
        C0553a c0553a3 = new C0553a(new int[]{b5, i6, b9});
        float[] a5 = c0553a.a();
        float[] a6 = c0553a3.a();
        float[] a7 = c0553a2.a();
        int i7 = 0;
        while (i7 < b5) {
            int i8 = 0;
            while (i8 < b9) {
                int i9 = 0;
                while (i9 < i6) {
                    float f5 = 0.0f;
                    int i10 = 0;
                    while (i10 < b8) {
                        while (i5 < b7) {
                            f5 += a5[(b6 * b7 * i7) + ((i10 + i9) * b7) + i5] * a7[(((i10 * b7) + i5) * b9) + i8];
                            i5++;
                        }
                        i10++;
                        i5 = 0;
                    }
                    a6[(i6 * b9 * i7) + (i9 * b9) + i8] = f5;
                    i9++;
                    i5 = 0;
                }
                i8++;
                i5 = 0;
            }
            i7++;
            i5 = 0;
        }
        return c0553a3;
    }

    public static final C0553a d(C0553a c0553a, C0553a c0553a2, C0553a c0553a3) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        Intrinsics.checkNotNullParameter(c0553a2, "w");
        Intrinsics.checkNotNullParameter(c0553a3, "b");
        int b5 = c0553a.b(0);
        int b6 = c0553a3.b(0);
        C0553a h5 = h(c0553a, c0553a2);
        float[] a5 = c0553a3.a();
        float[] a6 = h5.a();
        for (int i5 = 0; i5 < b5; i5++) {
            for (int i6 = 0; i6 < b6; i6++) {
                int i7 = (i5 * b6) + i6;
                a6[i7] = a6[i7] + a5[i6];
            }
        }
        return h5;
    }

    public static final C0553a e(String[] strArr, int i5, C0553a c0553a) {
        Intrinsics.checkNotNullParameter(strArr, "texts");
        Intrinsics.checkNotNullParameter(c0553a, "w");
        int length = strArr.length;
        int b5 = c0553a.b(1);
        C0553a c0553a2 = new C0553a(new int[]{length, i5, b5});
        float[] a5 = c0553a2.a();
        float[] a6 = c0553a.a();
        for (int i6 = 0; i6 < length; i6++) {
            int[] d5 = j.f8967a.d(strArr[i6], i5);
            for (int i7 = 0; i7 < i5; i7++) {
                System.arraycopy(a6, d5[i7] * b5, a5, (b5 * i5 * i6) + (b5 * i7), b5);
            }
        }
        return c0553a2;
    }

    public static final void f(C0553a c0553a, int i5) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        if (i5 >= c0553a.c()) {
            return;
        }
        int c5 = c0553a.c();
        int i6 = 1;
        for (int i7 = i5; i7 < c5; i7++) {
            i6 *= c0553a.b(i7);
        }
        int[] iArr = new int[i5 + 1];
        for (int i8 = 0; i8 < i5; i8++) {
            iArr[i8] = c0553a.b(i8);
        }
        iArr[i5] = i6;
        c0553a.d(iArr);
    }

    public static final C0553a g(C0553a c0553a, int i5) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        int b5 = c0553a.b(0);
        int b6 = c0553a.b(1);
        int b7 = c0553a.b(2);
        int i6 = (b6 - i5) + 1;
        C0553a c0553a2 = new C0553a(new int[]{b5, i6, b7});
        float[] a5 = c0553a.a();
        float[] a6 = c0553a2.a();
        for (int i7 = 0; i7 < b5; i7++) {
            for (int i8 = 0; i8 < b7; i8++) {
                for (int i9 = 0; i9 < i6; i9++) {
                    int i10 = i9 * b7;
                    int i11 = (i7 * i6 * b7) + i10 + i8;
                    int i12 = (i7 * b6 * b7) + i10 + i8;
                    a6[i11] = Float.MIN_VALUE;
                    for (int i13 = 0; i13 < i5; i13++) {
                        a6[i11] = Math.max(a6[i11], a5[i12 + (i13 * b7)]);
                    }
                }
            }
        }
        return c0553a2;
    }

    public static final C0553a h(C0553a c0553a, C0553a c0553a2) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        Intrinsics.checkNotNullParameter(c0553a2, "w");
        int b5 = c0553a.b(0);
        int b6 = c0553a2.b(0);
        int b7 = c0553a2.b(1);
        C0553a c0553a3 = new C0553a(new int[]{b5, b7});
        float[] a5 = c0553a.a();
        float[] a6 = c0553a2.a();
        float[] a7 = c0553a3.a();
        for (int i5 = 0; i5 < b5; i5++) {
            for (int i6 = 0; i6 < b7; i6++) {
                int i7 = (i5 * b7) + i6;
                a7[i7] = 0.0f;
                for (int i8 = 0; i8 < b6; i8++) {
                    a7[i7] = a7[i7] + (a5[(i5 * b6) + i8] * a6[(i8 * b7) + i6]);
                }
            }
        }
        return c0553a3;
    }

    public static final void i(C0553a c0553a) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        float[] a5 = c0553a.a();
        int length = a5.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (a5[i5] < 0.0f) {
                a5[i5] = 0.0f;
            }
        }
    }

    public static final void j(C0553a c0553a) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        int b5 = c0553a.b(0);
        int b6 = c0553a.b(1);
        float[] a5 = c0553a.a();
        for (int i5 = 0; i5 < b5; i5++) {
            int i6 = i5 * b6;
            int i7 = i6 + b6;
            float f5 = Float.MIN_VALUE;
            for (int i8 = i6; i8 < i7; i8++) {
                float f6 = a5[i8];
                if (f6 > f5) {
                    f5 = f6;
                }
            }
            float f7 = 0.0f;
            for (int i9 = i6; i9 < i7; i9++) {
                float exp = (float) Math.exp(a5[i9] - f5);
                a5[i9] = exp;
                f7 += exp;
            }
            while (i6 < i7) {
                a5[i6] = a5[i6] / f7;
                i6++;
            }
        }
    }

    public static final C0553a k(C0553a c0553a) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        int b5 = c0553a.b(0);
        int b6 = c0553a.b(1);
        C0553a c0553a2 = new C0553a(new int[]{b6, b5});
        float[] a5 = c0553a.a();
        float[] a6 = c0553a2.a();
        for (int i5 = 0; i5 < b5; i5++) {
            for (int i6 = 0; i6 < b6; i6++) {
                a6[(i6 * b5) + i5] = a5[(i5 * b6) + i6];
            }
        }
        return c0553a2;
    }

    public static final C0553a l(C0553a c0553a) {
        Intrinsics.checkNotNullParameter(c0553a, "x");
        int b5 = c0553a.b(0);
        int b6 = c0553a.b(1);
        int b7 = c0553a.b(2);
        C0553a c0553a2 = new C0553a(new int[]{b7, b6, b5});
        float[] a5 = c0553a.a();
        float[] a6 = c0553a2.a();
        for (int i5 = 0; i5 < b5; i5++) {
            for (int i6 = 0; i6 < b6; i6++) {
                for (int i7 = 0; i7 < b7; i7++) {
                    a6[(i7 * b5 * b6) + (i6 * b5) + i5] = a5[(i5 * b6 * b7) + (i6 * b7) + i7];
                }
            }
        }
        return c0553a2;
    }
}
