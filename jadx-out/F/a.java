package F;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a implements F.b.a {

    /* renamed from: l, reason: collision with root package name */
    private static float f624l = 0.001f;

    /* renamed from: b, reason: collision with root package name */
    private final F.b f626b;

    /* renamed from: c, reason: collision with root package name */
    protected final F.c f627c;

    /* renamed from: a, reason: collision with root package name */
    int f625a = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f628d = 8;

    /* renamed from: e, reason: collision with root package name */
    private F.i f629e = null;

    /* renamed from: f, reason: collision with root package name */
    private int[] f630f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    private int[] f631g = new int[8];

    /* renamed from: h, reason: collision with root package name */
    private float[] f632h = new float[8];

    /* renamed from: i, reason: collision with root package name */
    private int f633i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f634j = -1;

    /* renamed from: k, reason: collision with root package name */
    private boolean f635k = false;

    a(F.b bVar, F.c cVar) {
        this.f626b = bVar;
        this.f627c = cVar;
    }

    @Override // F.b.a
    public float a(F.b bVar, boolean z9) {
        float j9 = j(bVar.f636a);
        b(bVar.f636a, z9);
        F.b.a aVar = bVar.f640e;
        int c9 = aVar.c();
        for (int i9 = 0; i9 < c9; i9++) {
            F.i f9 = aVar.f(i9);
            i(f9, aVar.j(f9) * j9, z9);
        }
        return j9;
    }

    @Override // F.b.a
    public final float b(F.i iVar, boolean z9) {
        if (this.f629e == iVar) {
            this.f629e = null;
        }
        int i9 = this.f633i;
        if (i9 == -1) {
            return 0.0f;
        }
        int i10 = 0;
        int i11 = -1;
        while (i9 != -1 && i10 < this.f625a) {
            if (this.f630f[i9] == iVar.f682c) {
                if (i9 == this.f633i) {
                    this.f633i = this.f631g[i9];
                } else {
                    int[] iArr = this.f631g;
                    iArr[i11] = iArr[i9];
                }
                if (z9) {
                    iVar.c(this.f626b);
                }
                iVar.f692m--;
                this.f625a--;
                this.f630f[i9] = -1;
                if (this.f635k) {
                    this.f634j = i9;
                }
                return this.f632h[i9];
            }
            i10++;
            i11 = i9;
            i9 = this.f631g[i9];
        }
        return 0.0f;
    }

    @Override // F.b.a
    public int c() {
        return this.f625a;
    }

    @Override // F.b.a
    public final void clear() {
        int i9 = this.f633i;
        for (int i10 = 0; i9 != -1 && i10 < this.f625a; i10++) {
            F.i iVar = this.f627c.f645d[this.f630f[i9]];
            if (iVar != null) {
                iVar.c(this.f626b);
            }
            i9 = this.f631g[i9];
        }
        this.f633i = -1;
        this.f634j = -1;
        this.f635k = false;
        this.f625a = 0;
    }

    @Override // F.b.a
    public final void d(F.i iVar, float f9) {
        if (f9 == 0.0f) {
            b(iVar, true);
            return;
        }
        int i9 = this.f633i;
        if (i9 == -1) {
            this.f633i = 0;
            this.f632h[0] = f9;
            this.f630f[0] = iVar.f682c;
            this.f631g[0] = -1;
            iVar.f692m++;
            iVar.a(this.f626b);
            this.f625a++;
            if (this.f635k) {
                return;
            }
            int i10 = this.f634j + 1;
            this.f634j = i10;
            int[] iArr = this.f630f;
            if (i10 >= iArr.length) {
                this.f635k = true;
                this.f634j = iArr.length - 1;
                return;
            }
            return;
        }
        int i11 = -1;
        for (int i12 = 0; i9 != -1 && i12 < this.f625a; i12++) {
            int i13 = this.f630f[i9];
            int i14 = iVar.f682c;
            if (i13 == i14) {
                this.f632h[i9] = f9;
                return;
            }
            if (i13 < i14) {
                i11 = i9;
            }
            i9 = this.f631g[i9];
        }
        int i15 = this.f634j;
        int i16 = i15 + 1;
        if (this.f635k) {
            int[] iArr2 = this.f630f;
            if (iArr2[i15] != -1) {
                i15 = iArr2.length;
            }
        } else {
            i15 = i16;
        }
        int[] iArr3 = this.f630f;
        if (i15 >= iArr3.length && this.f625a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f630f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    i15 = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f630f;
        if (i15 >= iArr5.length) {
            i15 = iArr5.length;
            int i18 = this.f628d * 2;
            this.f628d = i18;
            this.f635k = false;
            this.f634j = i15 - 1;
            this.f632h = java.util.Arrays.copyOf(this.f632h, i18);
            this.f630f = java.util.Arrays.copyOf(this.f630f, this.f628d);
            this.f631g = java.util.Arrays.copyOf(this.f631g, this.f628d);
        }
        this.f630f[i15] = iVar.f682c;
        this.f632h[i15] = f9;
        if (i11 != -1) {
            int[] iArr6 = this.f631g;
            iArr6[i15] = iArr6[i11];
            iArr6[i11] = i15;
        } else {
            this.f631g[i15] = this.f633i;
            this.f633i = i15;
        }
        iVar.f692m++;
        iVar.a(this.f626b);
        int i19 = this.f625a + 1;
        this.f625a = i19;
        if (!this.f635k) {
            this.f634j++;
        }
        int[] iArr7 = this.f630f;
        if (i19 >= iArr7.length) {
            this.f635k = true;
        }
        if (this.f634j >= iArr7.length) {
            this.f635k = true;
            this.f634j = iArr7.length - 1;
        }
    }

    @Override // F.b.a
    public boolean e(F.i iVar) {
        int i9 = this.f633i;
        if (i9 == -1) {
            return false;
        }
        for (int i10 = 0; i9 != -1 && i10 < this.f625a; i10++) {
            if (this.f630f[i9] == iVar.f682c) {
                return true;
            }
            i9 = this.f631g[i9];
        }
        return false;
    }

    @Override // F.b.a
    public F.i f(int i9) {
        int i10 = this.f633i;
        for (int i11 = 0; i10 != -1 && i11 < this.f625a; i11++) {
            if (i11 == i9) {
                return this.f627c.f645d[this.f630f[i10]];
            }
            i10 = this.f631g[i10];
        }
        return null;
    }

    @Override // F.b.a
    public void g() {
        int i9 = this.f633i;
        for (int i10 = 0; i9 != -1 && i10 < this.f625a; i10++) {
            float[] fArr = this.f632h;
            fArr[i9] = fArr[i9] * (-1.0f);
            i9 = this.f631g[i9];
        }
    }

    @Override // F.b.a
    public float h(int i9) {
        int i10 = this.f633i;
        for (int i11 = 0; i10 != -1 && i11 < this.f625a; i11++) {
            if (i11 == i9) {
                return this.f632h[i10];
            }
            i10 = this.f631g[i10];
        }
        return 0.0f;
    }

    @Override // F.b.a
    public void i(F.i iVar, float f9, boolean z9) {
        float f10 = f624l;
        if (f9 <= (-f10) || f9 >= f10) {
            int i9 = this.f633i;
            if (i9 == -1) {
                this.f633i = 0;
                this.f632h[0] = f9;
                this.f630f[0] = iVar.f682c;
                this.f631g[0] = -1;
                iVar.f692m++;
                iVar.a(this.f626b);
                this.f625a++;
                if (this.f635k) {
                    return;
                }
                int i10 = this.f634j + 1;
                this.f634j = i10;
                int[] iArr = this.f630f;
                if (i10 >= iArr.length) {
                    this.f635k = true;
                    this.f634j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i11 = -1;
            for (int i12 = 0; i9 != -1 && i12 < this.f625a; i12++) {
                int i13 = this.f630f[i9];
                int i14 = iVar.f682c;
                if (i13 == i14) {
                    float[] fArr = this.f632h;
                    float f11 = fArr[i9] + f9;
                    float f12 = f624l;
                    if (f11 > (-f12) && f11 < f12) {
                        f11 = 0.0f;
                    }
                    fArr[i9] = f11;
                    if (f11 == 0.0f) {
                        if (i9 == this.f633i) {
                            this.f633i = this.f631g[i9];
                        } else {
                            int[] iArr2 = this.f631g;
                            iArr2[i11] = iArr2[i9];
                        }
                        if (z9) {
                            iVar.c(this.f626b);
                        }
                        if (this.f635k) {
                            this.f634j = i9;
                        }
                        iVar.f692m--;
                        this.f625a--;
                        return;
                    }
                    return;
                }
                if (i13 < i14) {
                    i11 = i9;
                }
                i9 = this.f631g[i9];
            }
            int i15 = this.f634j;
            int i16 = i15 + 1;
            if (this.f635k) {
                int[] iArr3 = this.f630f;
                if (iArr3[i15] != -1) {
                    i15 = iArr3.length;
                }
            } else {
                i15 = i16;
            }
            int[] iArr4 = this.f630f;
            if (i15 >= iArr4.length && this.f625a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f630f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        i15 = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f630f;
            if (i15 >= iArr6.length) {
                i15 = iArr6.length;
                int i18 = this.f628d * 2;
                this.f628d = i18;
                this.f635k = false;
                this.f634j = i15 - 1;
                this.f632h = java.util.Arrays.copyOf(this.f632h, i18);
                this.f630f = java.util.Arrays.copyOf(this.f630f, this.f628d);
                this.f631g = java.util.Arrays.copyOf(this.f631g, this.f628d);
            }
            this.f630f[i15] = iVar.f682c;
            this.f632h[i15] = f9;
            if (i11 != -1) {
                int[] iArr7 = this.f631g;
                iArr7[i15] = iArr7[i11];
                iArr7[i11] = i15;
            } else {
                this.f631g[i15] = this.f633i;
                this.f633i = i15;
            }
            iVar.f692m++;
            iVar.a(this.f626b);
            this.f625a++;
            if (!this.f635k) {
                this.f634j++;
            }
            int i19 = this.f634j;
            int[] iArr8 = this.f630f;
            if (i19 >= iArr8.length) {
                this.f635k = true;
                this.f634j = iArr8.length - 1;
            }
        }
    }

    @Override // F.b.a
    public final float j(F.i iVar) {
        int i9 = this.f633i;
        for (int i10 = 0; i9 != -1 && i10 < this.f625a; i10++) {
            if (this.f630f[i9] == iVar.f682c) {
                return this.f632h[i9];
            }
            i9 = this.f631g[i9];
        }
        return 0.0f;
    }

    @Override // F.b.a
    public void k(float f9) {
        int i9 = this.f633i;
        for (int i10 = 0; i9 != -1 && i10 < this.f625a; i10++) {
            float[] fArr = this.f632h;
            fArr[i9] = fArr[i9] / f9;
            i9 = this.f631g[i9];
        }
    }

    public java.lang.String toString() {
        int i9 = this.f633i;
        java.lang.String str = "";
        for (int i10 = 0; i9 != -1 && i10 < this.f625a; i10++) {
            str = ((str + " -> ") + this.f632h[i9] + " : ") + this.f627c.f645d[this.f630f[i9]];
            i9 = this.f631g[i9];
        }
        return str;
    }
}
