package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class k {

    /* renamed from: A, reason: collision with root package name */
    byte[] f30371A;

    /* renamed from: B, reason: collision with root package name */
    int f30372B;

    /* renamed from: C, reason: collision with root package name */
    int f30373C;

    /* renamed from: D, reason: collision with root package name */
    int f30374D;

    /* renamed from: E, reason: collision with root package name */
    int f30375E;

    /* renamed from: F, reason: collision with root package name */
    int f30376F;

    /* renamed from: G, reason: collision with root package name */
    int f30377G;

    /* renamed from: H, reason: collision with root package name */
    byte[] f30378H;

    /* renamed from: I, reason: collision with root package name */
    int f30379I;

    /* renamed from: J, reason: collision with root package name */
    int f30380J;

    /* renamed from: K, reason: collision with root package name */
    int f30381K;

    /* renamed from: L, reason: collision with root package name */
    int f30382L;

    /* renamed from: M, reason: collision with root package name */
    int f30383M;

    /* renamed from: N, reason: collision with root package name */
    int f30384N;

    /* renamed from: O, reason: collision with root package name */
    int f30385O;

    /* renamed from: P, reason: collision with root package name */
    int f30386P;

    /* renamed from: U, reason: collision with root package name */
    int f30391U;

    /* renamed from: V, reason: collision with root package name */
    int f30392V;

    /* renamed from: W, reason: collision with root package name */
    int f30393W;

    /* renamed from: X, reason: collision with root package name */
    int f30394X;

    /* renamed from: Y, reason: collision with root package name */
    int f30395Y;

    /* renamed from: Z, reason: collision with root package name */
    byte[] f30396Z;

    /* renamed from: b, reason: collision with root package name */
    int f30398b;

    /* renamed from: d, reason: collision with root package name */
    byte[] f30400d;

    /* renamed from: g, reason: collision with root package name */
    int f30403g;

    /* renamed from: h, reason: collision with root package name */
    boolean f30404h;

    /* renamed from: i, reason: collision with root package name */
    boolean f30405i;

    /* renamed from: j, reason: collision with root package name */
    boolean f30406j;

    /* renamed from: w, reason: collision with root package name */
    int f30419w;

    /* renamed from: x, reason: collision with root package name */
    int f30420x;

    /* renamed from: y, reason: collision with root package name */
    int f30421y;

    /* renamed from: z, reason: collision with root package name */
    byte[] f30422z;

    /* renamed from: a, reason: collision with root package name */
    int f30397a = 0;

    /* renamed from: c, reason: collision with root package name */
    final q8.a f30399c = new q8.a();

    /* renamed from: e, reason: collision with root package name */
    final int[] f30401e = new int[3240];

    /* renamed from: f, reason: collision with root package name */
    final int[] f30402f = new int[3240];

    /* renamed from: k, reason: collision with root package name */
    final q8.h f30407k = new q8.h();

    /* renamed from: l, reason: collision with root package name */
    final q8.h f30408l = new q8.h();

    /* renamed from: m, reason: collision with root package name */
    final q8.h f30409m = new q8.h();

    /* renamed from: n, reason: collision with root package name */
    final int[] f30410n = new int[3];

    /* renamed from: o, reason: collision with root package name */
    final int[] f30411o = new int[3];

    /* renamed from: p, reason: collision with root package name */
    final int[] f30412p = new int[6];

    /* renamed from: q, reason: collision with root package name */
    final int[] f30413q = {16, 15, 11, 4};

    /* renamed from: r, reason: collision with root package name */
    int f30414r = 0;

    /* renamed from: s, reason: collision with root package name */
    int f30415s = 0;

    /* renamed from: t, reason: collision with root package name */
    int f30416t = 0;

    /* renamed from: u, reason: collision with root package name */
    boolean f30417u = false;

    /* renamed from: v, reason: collision with root package name */
    int f30418v = 0;

    /* renamed from: Q, reason: collision with root package name */
    int f30387Q = 0;

    /* renamed from: R, reason: collision with root package name */
    long f30388R = 0;

    /* renamed from: S, reason: collision with root package name */
    byte[] f30389S = new byte[0];

    /* renamed from: T, reason: collision with root package name */
    int f30390T = 0;

    k() {
    }

    static void a(q8.k kVar) {
        int i9 = kVar.f30397a;
        if (i9 == 0) {
            throw new java.lang.IllegalStateException("State MUST be initialized");
        }
        if (i9 == 11) {
            return;
        }
        kVar.f30397a = 11;
        q8.a.b(kVar.f30399c);
    }

    private static int b(q8.a aVar) {
        if (q8.a.i(aVar, 1) == 0) {
            return 16;
        }
        int i9 = q8.a.i(aVar, 3);
        if (i9 != 0) {
            return i9 + 17;
        }
        int i10 = q8.a.i(aVar, 3);
        if (i10 != 0) {
            return i10 + 8;
        }
        return 17;
    }

    static void c(q8.k kVar, java.io.InputStream inputStream) {
        if (kVar.f30397a != 0) {
            throw new java.lang.IllegalStateException("State MUST be uninitialized");
        }
        q8.a.e(kVar.f30399c, inputStream);
        int b9 = b(kVar.f30399c);
        if (b9 == 9) {
            throw new q8.c("Invalid 'windowBits' code");
        }
        int i9 = 1 << b9;
        kVar.f30386P = i9;
        kVar.f30385O = i9 - 16;
        kVar.f30397a = 1;
    }
}
