package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class k {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        I8.g.w(iArr, iArr2, iArr3);
        I8.g.v(iArr, 8, iArr2, 8, iArr3, 16);
        int e9 = I8.g.e(iArr3, 8, iArr3, 16);
        int c9 = e9 + I8.g.c(iArr3, 24, iArr3, 16, I8.g.c(iArr3, 0, iArr3, 8, 0) + e9);
        int[] f9 = I8.g.f();
        int[] f10 = I8.g.f();
        boolean z9 = I8.g.j(iArr, 8, iArr, 0, f9, 0) != I8.g.j(iArr2, 8, iArr2, 0, f10, 0);
        int[] h9 = I8.g.h();
        I8.g.w(f9, f10, h9);
        I8.m.f(32, c9 + (z9 ? I8.m.d(16, h9, 0, iArr3, 8) : I8.m.L(16, h9, 0, iArr3, 8)), iArr3, 24);
    }

    public static void b(int[] iArr, int[] iArr2) {
        I8.g.D(iArr, iArr2);
        I8.g.C(iArr, 8, iArr2, 16);
        int e9 = I8.g.e(iArr2, 8, iArr2, 16);
        int c9 = e9 + I8.g.c(iArr2, 24, iArr2, 16, I8.g.c(iArr2, 0, iArr2, 8, 0) + e9);
        int[] f9 = I8.g.f();
        I8.g.j(iArr, 8, iArr, 0, f9, 0);
        int[] h9 = I8.g.h();
        I8.g.D(f9, h9);
        I8.m.f(32, c9 + I8.m.L(16, h9, 0, iArr2, 8), iArr2, 24);
    }
}
