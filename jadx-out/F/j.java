package F;

/* loaded from: /home/user/ff_apk/classes.dex */
public class j implements F.b.a {

    /* renamed from: n, reason: collision with root package name */
    private static float f700n = 0.001f;

    /* renamed from: a, reason: collision with root package name */
    private final int f701a = -1;

    /* renamed from: b, reason: collision with root package name */
    private int f702b = 16;

    /* renamed from: c, reason: collision with root package name */
    private int f703c = 16;

    /* renamed from: d, reason: collision with root package name */
    int[] f704d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    int[] f705e = new int[16];

    /* renamed from: f, reason: collision with root package name */
    int[] f706f = new int[16];

    /* renamed from: g, reason: collision with root package name */
    float[] f707g = new float[16];

    /* renamed from: h, reason: collision with root package name */
    int[] f708h = new int[16];

    /* renamed from: i, reason: collision with root package name */
    int[] f709i = new int[16];

    /* renamed from: j, reason: collision with root package name */
    int f710j = 0;

    /* renamed from: k, reason: collision with root package name */
    int f711k = -1;

    /* renamed from: l, reason: collision with root package name */
    private final F.b f712l;

    /* renamed from: m, reason: collision with root package name */
    protected final F.c f713m;

    j(F.b bVar, F.c cVar) {
        this.f712l = bVar;
        this.f713m = cVar;
        clear();
    }

    private void l(F.i iVar, int i9) {
        int[] iArr;
        int i10 = iVar.f682c % this.f703c;
        int[] iArr2 = this.f704d;
        int i11 = iArr2[i10];
        if (i11 == -1) {
            iArr2[i10] = i9;
        } else {
            while (true) {
                iArr = this.f705e;
                int i12 = iArr[i11];
                if (i12 == -1) {
                    break;
                } else {
                    i11 = i12;
                }
            }
            iArr[i11] = i9;
        }
        this.f705e[i9] = -1;
    }

    private void m(int i9, F.i iVar, float f9) {
        this.f706f[i9] = iVar.f682c;
        this.f707g[i9] = f9;
        this.f708h[i9] = -1;
        this.f709i[i9] = -1;
        iVar.a(this.f712l);
        iVar.f692m++;
        this.f710j++;
    }

    private int n() {
        for (int i9 = 0; i9 < this.f702b; i9++) {
            if (this.f706f[i9] == -1) {
                return i9;
            }
        }
        return -1;
    }

    private void o() {
        int i9 = this.f702b * 2;
        this.f706f = java.util.Arrays.copyOf(this.f706f, i9);
        this.f707g = java.util.Arrays.copyOf(this.f707g, i9);
        this.f708h = java.util.Arrays.copyOf(this.f708h, i9);
        this.f709i = java.util.Arrays.copyOf(this.f709i, i9);
        this.f705e = java.util.Arrays.copyOf(this.f705e, i9);
        for (int i10 = this.f702b; i10 < i9; i10++) {
            this.f706f[i10] = -1;
            this.f705e[i10] = -1;
        }
        this.f702b = i9;
    }

    private void q(int i9, F.i iVar, float f9) {
        int n9 = n();
        m(n9, iVar, f9);
        if (i9 != -1) {
            this.f708h[n9] = i9;
            int[] iArr = this.f709i;
            iArr[n9] = iArr[i9];
            iArr[i9] = n9;
        } else {
            this.f708h[n9] = -1;
            if (this.f710j > 0) {
                this.f709i[n9] = this.f711k;
                this.f711k = n9;
            } else {
                this.f709i[n9] = -1;
            }
        }
        int i10 = this.f709i[n9];
        if (i10 != -1) {
            this.f708h[i10] = n9;
        }
        l(iVar, n9);
    }

    private void r(F.i iVar) {
        int[] iArr;
        int i9;
        int i10 = iVar.f682c;
        int i11 = i10 % this.f703c;
        int[] iArr2 = this.f704d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            return;
        }
        if (this.f706f[i12] == i10) {
            int[] iArr3 = this.f705e;
            iArr2[i11] = iArr3[i12];
            iArr3[i12] = -1;
            return;
        }
        while (true) {
            iArr = this.f705e;
            i9 = iArr[i12];
            if (i9 == -1 || this.f706f[i9] == i10) {
                break;
            } else {
                i12 = i9;
            }
        }
        if (i9 == -1 || this.f706f[i9] != i10) {
            return;
        }
        iArr[i12] = iArr[i9];
        iArr[i9] = -1;
    }

    @Override // F.b.a
    public float a(F.b bVar, boolean z9) {
        float j9 = j(bVar.f636a);
        b(bVar.f636a, z9);
        F.j jVar = (F.j) bVar.f640e;
        int c9 = jVar.c();
        int i9 = 0;
        int i10 = 0;
        while (i9 < c9) {
            int i11 = jVar.f706f[i10];
            if (i11 != -1) {
                i(this.f713m.f645d[i11], jVar.f707g[i10] * j9, z9);
                i9++;
            }
            i10++;
        }
        return j9;
    }

    @Override // F.b.a
    public float b(F.i iVar, boolean z9) {
        int p9 = p(iVar);
        if (p9 == -1) {
            return 0.0f;
        }
        r(iVar);
        float f9 = this.f707g[p9];
        if (this.f711k == p9) {
            this.f711k = this.f709i[p9];
        }
        this.f706f[p9] = -1;
        int[] iArr = this.f708h;
        int i9 = iArr[p9];
        if (i9 != -1) {
            int[] iArr2 = this.f709i;
            iArr2[i9] = iArr2[p9];
        }
        int i10 = this.f709i[p9];
        if (i10 != -1) {
            iArr[i10] = iArr[p9];
        }
        this.f710j--;
        iVar.f692m--;
        if (z9) {
            iVar.c(this.f712l);
        }
        return f9;
    }

    @Override // F.b.a
    public int c() {
        return this.f710j;
    }

    @Override // F.b.a
    public void clear() {
        int i9 = this.f710j;
        for (int i10 = 0; i10 < i9; i10++) {
            F.i f9 = f(i10);
            if (f9 != null) {
                f9.c(this.f712l);
            }
        }
        for (int i11 = 0; i11 < this.f702b; i11++) {
            this.f706f[i11] = -1;
            this.f705e[i11] = -1;
        }
        for (int i12 = 0; i12 < this.f703c; i12++) {
            this.f704d[i12] = -1;
        }
        this.f710j = 0;
        this.f711k = -1;
    }

    @Override // F.b.a
    public void d(F.i iVar, float f9) {
        float f10 = f700n;
        if (f9 > (-f10) && f9 < f10) {
            b(iVar, true);
            return;
        }
        if (this.f710j == 0) {
            m(0, iVar, f9);
            l(iVar, 0);
            this.f711k = 0;
            return;
        }
        int p9 = p(iVar);
        if (p9 != -1) {
            this.f707g[p9] = f9;
            return;
        }
        if (this.f710j + 1 >= this.f702b) {
            o();
        }
        int i9 = this.f710j;
        int i10 = this.f711k;
        int i11 = -1;
        for (int i12 = 0; i12 < i9; i12++) {
            int i13 = this.f706f[i10];
            int i14 = iVar.f682c;
            if (i13 == i14) {
                this.f707g[i10] = f9;
                return;
            }
            if (i13 < i14) {
                i11 = i10;
            }
            i10 = this.f709i[i10];
            if (i10 == -1) {
                break;
            }
        }
        q(i11, iVar, f9);
    }

    @Override // F.b.a
    public boolean e(F.i iVar) {
        return p(iVar) != -1;
    }

    @Override // F.b.a
    public F.i f(int i9) {
        int i10 = this.f710j;
        if (i10 == 0) {
            return null;
        }
        int i11 = this.f711k;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 == i9 && i11 != -1) {
                return this.f713m.f645d[this.f706f[i11]];
            }
            i11 = this.f709i[i11];
            if (i11 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // F.b.a
    public void g() {
        int i9 = this.f710j;
        int i10 = this.f711k;
        for (int i11 = 0; i11 < i9; i11++) {
            float[] fArr = this.f707g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f709i[i10];
            if (i10 == -1) {
                return;
            }
        }
    }

    @Override // F.b.a
    public float h(int i9) {
        int i10 = this.f710j;
        int i11 = this.f711k;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 == i9) {
                return this.f707g[i11];
            }
            i11 = this.f709i[i11];
            if (i11 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // F.b.a
    public void i(F.i iVar, float f9, boolean z9) {
        float f10 = f700n;
        if (f9 <= (-f10) || f9 >= f10) {
            int p9 = p(iVar);
            if (p9 == -1) {
                d(iVar, f9);
                return;
            }
            float[] fArr = this.f707g;
            float f11 = fArr[p9] + f9;
            fArr[p9] = f11;
            float f12 = f700n;
            if (f11 <= (-f12) || f11 >= f12) {
                return;
            }
            fArr[p9] = 0.0f;
            b(iVar, z9);
        }
    }

    @Override // F.b.a
    public float j(F.i iVar) {
        int p9 = p(iVar);
        if (p9 != -1) {
            return this.f707g[p9];
        }
        return 0.0f;
    }

    @Override // F.b.a
    public void k(float f9) {
        int i9 = this.f710j;
        int i10 = this.f711k;
        for (int i11 = 0; i11 < i9; i11++) {
            float[] fArr = this.f707g;
            fArr[i10] = fArr[i10] / f9;
            i10 = this.f709i[i10];
            if (i10 == -1) {
                return;
            }
        }
    }

    public int p(F.i iVar) {
        if (this.f710j == 0) {
            return -1;
        }
        int i9 = iVar.f682c;
        int i10 = this.f704d[i9 % this.f703c];
        if (i10 == -1) {
            return -1;
        }
        if (this.f706f[i10] == i9) {
            return i10;
        }
        do {
            i10 = this.f705e[i10];
            if (i10 == -1) {
                break;
            }
        } while (this.f706f[i10] != i9);
        if (i10 != -1 && this.f706f[i10] == i9) {
            return i10;
        }
        return -1;
    }

    public java.lang.String toString() {
        java.lang.String str = hashCode() + " { ";
        int i9 = this.f710j;
        for (int i10 = 0; i10 < i9; i10++) {
            F.i f9 = f(i10);
            if (f9 != null) {
                java.lang.String str2 = str + f9 + " = " + h(i10) + " ";
                int p9 = p(f9);
                java.lang.String str3 = str2 + "[p: ";
                java.lang.String str4 = (this.f708h[p9] != -1 ? str3 + this.f713m.f645d[this.f706f[this.f708h[p9]]] : str3 + "none") + ", n: ";
                str = (this.f709i[p9] != -1 ? str4 + this.f713m.f645d[this.f706f[this.f709i[p9]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
