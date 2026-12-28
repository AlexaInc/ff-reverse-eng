package F;

/* loaded from: /home/user/ff_apk/classes.dex */
public class i {

    /* renamed from: o, reason: collision with root package name */
    private static int f679o = 1;

    /* renamed from: a, reason: collision with root package name */
    public boolean f680a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f681b;

    /* renamed from: f, reason: collision with root package name */
    public float f685f;

    /* renamed from: j, reason: collision with root package name */
    F.i.a f689j;

    /* renamed from: c, reason: collision with root package name */
    public int f682c = -1;

    /* renamed from: d, reason: collision with root package name */
    int f683d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f684e = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f686g = false;

    /* renamed from: h, reason: collision with root package name */
    float[] f687h = new float[9];

    /* renamed from: i, reason: collision with root package name */
    float[] f688i = new float[9];

    /* renamed from: k, reason: collision with root package name */
    F.b[] f690k = new F.b[16];

    /* renamed from: l, reason: collision with root package name */
    int f691l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f692m = 0;

    /* renamed from: n, reason: collision with root package name */
    java.util.HashSet f693n = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(F.i.a aVar, java.lang.String str) {
        this.f689j = aVar;
    }

    static void b() {
        f679o++;
    }

    public final void a(F.b bVar) {
        int i9 = 0;
        while (true) {
            int i10 = this.f691l;
            if (i9 >= i10) {
                F.b[] bVarArr = this.f690k;
                if (i10 >= bVarArr.length) {
                    this.f690k = (F.b[]) java.util.Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                F.b[] bVarArr2 = this.f690k;
                int i11 = this.f691l;
                bVarArr2[i11] = bVar;
                this.f691l = i11 + 1;
                return;
            }
            if (this.f690k[i9] == bVar) {
                return;
            } else {
                i9++;
            }
        }
    }

    public final void c(F.b bVar) {
        int i9 = this.f691l;
        int i10 = 0;
        while (i10 < i9) {
            if (this.f690k[i10] == bVar) {
                while (i10 < i9 - 1) {
                    F.b[] bVarArr = this.f690k;
                    int i11 = i10 + 1;
                    bVarArr[i10] = bVarArr[i11];
                    i10 = i11;
                }
                this.f691l--;
                return;
            }
            i10++;
        }
    }

    public void d() {
        this.f681b = null;
        this.f689j = F.i.a.UNKNOWN;
        this.f684e = 0;
        this.f682c = -1;
        this.f683d = -1;
        this.f685f = 0.0f;
        this.f686g = false;
        int i9 = this.f691l;
        for (int i10 = 0; i10 < i9; i10++) {
            this.f690k[i10] = null;
        }
        this.f691l = 0;
        this.f692m = 0;
        this.f680a = false;
        java.util.Arrays.fill(this.f688i, 0.0f);
    }

    public void e(F.d dVar, float f9) {
        this.f685f = f9;
        this.f686g = true;
        int i9 = this.f691l;
        for (int i10 = 0; i10 < i9; i10++) {
            this.f690k[i10].B(dVar, this, false);
        }
        this.f691l = 0;
    }

    public void f(F.i.a aVar, java.lang.String str) {
        this.f689j = aVar;
    }

    public final void g(F.b bVar) {
        int i9 = this.f691l;
        for (int i10 = 0; i10 < i9; i10++) {
            this.f690k[i10].C(bVar, false);
        }
        this.f691l = 0;
    }

    public java.lang.String toString() {
        if (this.f681b != null) {
            return "" + this.f681b;
        }
        return "" + this.f682c;
    }
}
