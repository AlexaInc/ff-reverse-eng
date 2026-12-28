package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class i {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        I8.e.v(iArr, iArr2, iArr3);
        I8.e.u(iArr, 6, iArr2, 6, iArr3, 12);
        int d9 = I8.e.d(iArr3, 6, iArr3, 12);
        int c9 = d9 + I8.e.c(iArr3, 18, iArr3, 12, I8.e.c(iArr3, 0, iArr3, 6, 0) + d9);
        int[] e9 = I8.e.e();
        int[] e10 = I8.e.e();
        boolean z9 = I8.e.i(iArr, 6, iArr, 0, e9, 0) != I8.e.i(iArr2, 6, iArr2, 0, e10, 0);
        int[] g9 = I8.e.g();
        I8.e.v(e9, e10, g9);
        I8.m.f(24, c9 + (z9 ? I8.m.d(12, g9, 0, iArr3, 6) : I8.m.L(12, g9, 0, iArr3, 6)), iArr3, 18);
    }

    public static void b(int[] iArr, int[] iArr2) {
        I8.e.B(iArr, iArr2);
        I8.e.A(iArr, 6, iArr2, 12);
        int d9 = I8.e.d(iArr2, 6, iArr2, 12);
        int c9 = d9 + I8.e.c(iArr2, 18, iArr2, 12, I8.e.c(iArr2, 0, iArr2, 6, 0) + d9);
        int[] e9 = I8.e.e();
        I8.e.i(iArr, 6, iArr, 0, e9, 0);
        int[] g9 = I8.e.g();
        I8.e.B(e9, g9);
        I8.m.f(24, c9 + I8.m.L(12, g9, 0, iArr2, 6), iArr2, 18);
    }
}
