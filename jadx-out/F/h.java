package F;

/* loaded from: /home/user/ff_apk/classes.dex */
public class h extends F.b {

    /* renamed from: g, reason: collision with root package name */
    private int f669g;

    /* renamed from: h, reason: collision with root package name */
    private F.i[] f670h;

    /* renamed from: i, reason: collision with root package name */
    private F.i[] f671i;

    /* renamed from: j, reason: collision with root package name */
    private int f672j;

    /* renamed from: k, reason: collision with root package name */
    F.h.b f673k;

    /* renamed from: l, reason: collision with root package name */
    F.c f674l;

    class a implements java.util.Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(F.i iVar, F.i iVar2) {
            return iVar.f682c - iVar2.f682c;
        }
    }

    class b implements java.lang.Comparable {

        /* renamed from: a, reason: collision with root package name */
        F.i f676a;

        /* renamed from: b, reason: collision with root package name */
        F.h f677b;

        public b(F.h hVar) {
            this.f677b = hVar;
        }

        public boolean a(F.i iVar, float f9) {
            boolean z9 = true;
            if (!this.f676a.f680a) {
                for (int i9 = 0; i9 < 9; i9++) {
                    float f10 = iVar.f688i[i9];
                    if (f10 != 0.0f) {
                        float f11 = f10 * f9;
                        if (java.lang.Math.abs(f11) < 1.0E-4f) {
                            f11 = 0.0f;
                        }
                        this.f676a.f688i[i9] = f11;
                    } else {
                        this.f676a.f688i[i9] = 0.0f;
                    }
                }
                return true;
            }
            for (int i10 = 0; i10 < 9; i10++) {
                float[] fArr = this.f676a.f688i;
                float f12 = fArr[i10] + (iVar.f688i[i10] * f9);
                fArr[i10] = f12;
                if (java.lang.Math.abs(f12) < 1.0E-4f) {
                    this.f676a.f688i[i10] = 0.0f;
                } else {
                    z9 = false;
                }
            }
            if (z9) {
                F.h.this.G(this.f676a);
            }
            return false;
        }

        public void b(F.i iVar) {
            this.f676a = iVar;
        }

        public final boolean c() {
            for (int i9 = 8; i9 >= 0; i9--) {
                float f9 = this.f676a.f688i[i9];
                if (f9 > 0.0f) {
                    return false;
                }
                if (f9 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(java.lang.Object obj) {
            return this.f676a.f682c - ((F.i) obj).f682c;
        }

        public final boolean d(F.i iVar) {
            int i9 = 8;
            while (true) {
                if (i9 < 0) {
                    break;
                }
                float f9 = iVar.f688i[i9];
                float f10 = this.f676a.f688i[i9];
                if (f10 == f9) {
                    i9--;
                } else if (f10 < f9) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            java.util.Arrays.fill(this.f676a.f688i, 0.0f);
        }

        public java.lang.String toString() {
            java.lang.String str = "[ ";
            if (this.f676a != null) {
                for (int i9 = 0; i9 < 9; i9++) {
                    str = str + this.f676a.f688i[i9] + " ";
                }
            }
            return str + "] " + this.f676a;
        }
    }

    public h(F.c cVar) {
        super(cVar);
        this.f669g = 128;
        this.f670h = new F.i[128];
        this.f671i = new F.i[128];
        this.f672j = 0;
        this.f673k = new F.h.b(this);
        this.f674l = cVar;
    }

    private final void F(F.i iVar) {
        int i9;
        int i10 = this.f672j + 1;
        F.i[] iVarArr = this.f670h;
        if (i10 > iVarArr.length) {
            F.i[] iVarArr2 = (F.i[]) java.util.Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f670h = iVarArr2;
            this.f671i = (F.i[]) java.util.Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        F.i[] iVarArr3 = this.f670h;
        int i11 = this.f672j;
        iVarArr3[i11] = iVar;
        int i12 = i11 + 1;
        this.f672j = i12;
        if (i12 > 1 && iVarArr3[i11].f682c > iVar.f682c) {
            int i13 = 0;
            while (true) {
                i9 = this.f672j;
                if (i13 >= i9) {
                    break;
                }
                this.f671i[i13] = this.f670h[i13];
                i13++;
            }
            java.util.Arrays.sort(this.f671i, 0, i9, new F.h.a());
            for (int i14 = 0; i14 < this.f672j; i14++) {
                this.f670h[i14] = this.f671i[i14];
            }
        }
        iVar.f680a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(F.i iVar) {
        int i9 = 0;
        while (i9 < this.f672j) {
            if (this.f670h[i9] == iVar) {
                while (true) {
                    int i10 = this.f672j;
                    if (i9 >= i10 - 1) {
                        this.f672j = i10 - 1;
                        iVar.f680a = false;
                        return;
                    } else {
                        F.i[] iVarArr = this.f670h;
                        int i11 = i9 + 1;
                        iVarArr[i9] = iVarArr[i11];
                        i9 = i11;
                    }
                }
            } else {
                i9++;
            }
        }
    }

    @Override // F.b
    public void C(F.b bVar, boolean z9) {
        F.i iVar = bVar.f636a;
        if (iVar == null) {
            return;
        }
        F.b.a aVar = bVar.f640e;
        int c9 = aVar.c();
        for (int i9 = 0; i9 < c9; i9++) {
            F.i f9 = aVar.f(i9);
            float h9 = aVar.h(i9);
            this.f673k.b(f9);
            if (this.f673k.a(iVar, h9)) {
                F(f9);
            }
            this.f637b += bVar.f637b * h9;
        }
        G(iVar);
    }

    @Override // F.b, F.d.a
    public void b(F.i iVar) {
        this.f673k.b(iVar);
        this.f673k.e();
        iVar.f688i[iVar.f684e] = 1.0f;
        F(iVar);
    }

    @Override // F.b, F.d.a
    public F.i c(F.d dVar, boolean[] zArr) {
        int i9 = -1;
        for (int i10 = 0; i10 < this.f672j; i10++) {
            F.i iVar = this.f670h[i10];
            if (!zArr[iVar.f682c]) {
                this.f673k.b(iVar);
                if (i9 == -1) {
                    if (!this.f673k.c()) {
                    }
                    i9 = i10;
                } else {
                    if (!this.f673k.d(this.f670h[i9])) {
                    }
                    i9 = i10;
                }
            }
        }
        if (i9 == -1) {
            return null;
        }
        return this.f670h[i9];
    }

    @Override // F.b, F.d.a
    public void clear() {
        this.f672j = 0;
        this.f637b = 0.0f;
    }

    @Override // F.b
    public java.lang.String toString() {
        java.lang.String str = " goal -> (" + this.f637b + ") : ";
        for (int i9 = 0; i9 < this.f672j; i9++) {
            this.f673k.b(this.f670h[i9]);
            str = str + this.f673k + " ";
        }
        return str;
    }
}
