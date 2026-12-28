package F;

import F.b;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a implements b.a {

    /* renamed from: l, reason: collision with root package name */
    private static float f402l = 0.001f;

    /* renamed from: b, reason: collision with root package name */
    private final b f404b;

    /* renamed from: c, reason: collision with root package name */
    protected final c f405c;

    /* renamed from: a, reason: collision with root package name */
    int f403a = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f406d = 8;

    /* renamed from: e, reason: collision with root package name */
    private i f407e = null;

    /* renamed from: f, reason: collision with root package name */
    private int[] f408f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    private int[] f409g = new int[8];

    /* renamed from: h, reason: collision with root package name */
    private float[] f410h = new float[8];

    /* renamed from: i, reason: collision with root package name */
    private int f411i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f412j = -1;

    /* renamed from: k, reason: collision with root package name */
    private boolean f413k = false;

    a(b bVar, c cVar) {
        this.f404b = bVar;
        this.f405c = cVar;
    }

    @Override // F.b.a
    public float a(b bVar, boolean z5) {
        float j5 = j(bVar.f414a);
        b(bVar.f414a, z5);
        b.a aVar = bVar.f418e;
        int c5 = aVar.c();
        for (int i5 = 0; i5 < c5; i5++) {
            i f5 = aVar.f(i5);
            i(f5, aVar.j(f5) * j5, z5);
        }
        return j5;
    }

    @Override // F.b.a
    public final float b(i iVar, boolean z5) {
        if (this.f407e == iVar) {
            this.f407e = null;
        }
        int i5 = this.f411i;
        if (i5 == -1) {
            return 0.0f;
        }
        int i6 = 0;
        int i7 = -1;
        while (i5 != -1 && i6 < this.f403a) {
            if (this.f408f[i5] == iVar.f460c) {
                if (i5 == this.f411i) {
                    this.f411i = this.f409g[i5];
                } else {
                    int[] iArr = this.f409g;
                    iArr[i7] = iArr[i5];
                }
                if (z5) {
                    iVar.c(this.f404b);
                }
                iVar.f470m--;
                this.f403a--;
                this.f408f[i5] = -1;
                if (this.f413k) {
                    this.f412j = i5;
                }
                return this.f410h[i5];
            }
            i6++;
            i7 = i5;
            i5 = this.f409g[i5];
        }
        return 0.0f;
    }

    @Override // F.b.a
    public int c() {
        return this.f403a;
    }

    @Override // F.b.a
    public final void clear() {
        int i5 = this.f411i;
        for (int i6 = 0; i5 != -1 && i6 < this.f403a; i6++) {
            i iVar = this.f405c.f423d[this.f408f[i5]];
            if (iVar != null) {
                iVar.c(this.f404b);
            }
            i5 = this.f409g[i5];
        }
        this.f411i = -1;
        this.f412j = -1;
        this.f413k = false;
        this.f403a = 0;
    }

    @Override // F.b.a
    public final void d(i iVar, float f5) {
        if (f5 == 0.0f) {
            b(iVar, true);
            return;
        }
        int i5 = this.f411i;
        if (i5 == -1) {
            this.f411i = 0;
            this.f410h[0] = f5;
            this.f408f[0] = iVar.f460c;
            this.f409g[0] = -1;
            iVar.f470m++;
            iVar.a(this.f404b);
            this.f403a++;
            if (this.f413k) {
                return;
            }
            int i6 = this.f412j + 1;
            this.f412j = i6;
            int[] iArr = this.f408f;
            if (i6 >= iArr.length) {
                this.f413k = true;
                this.f412j = iArr.length - 1;
                return;
            }
            return;
        }
        int i7 = -1;
        for (int i8 = 0; i5 != -1 && i8 < this.f403a; i8++) {
            int i9 = this.f408f[i5];
            int i10 = iVar.f460c;
            if (i9 == i10) {
                this.f410h[i5] = f5;
                return;
            }
            if (i9 < i10) {
                i7 = i5;
            }
            i5 = this.f409g[i5];
        }
        int i11 = this.f412j;
        int i12 = i11 + 1;
        if (this.f413k) {
            int[] iArr2 = this.f408f;
            if (iArr2[i11] != -1) {
                i11 = iArr2.length;
            }
        } else {
            i11 = i12;
        }
        int[] iArr3 = this.f408f;
        if (i11 >= iArr3.length && this.f403a < iArr3.length) {
            int i13 = 0;
            while (true) {
                int[] iArr4 = this.f408f;
                if (i13 >= iArr4.length) {
                    break;
                }
                if (iArr4[i13] == -1) {
                    i11 = i13;
                    break;
                }
                i13++;
            }
        }
        int[] iArr5 = this.f408f;
        if (i11 >= iArr5.length) {
            i11 = iArr5.length;
            int i14 = this.f406d * 2;
            this.f406d = i14;
            this.f413k = false;
            this.f412j = i11 - 1;
            this.f410h = Arrays.copyOf(this.f410h, i14);
            this.f408f = Arrays.copyOf(this.f408f, this.f406d);
            this.f409g = Arrays.copyOf(this.f409g, this.f406d);
        }
        this.f408f[i11] = iVar.f460c;
        this.f410h[i11] = f5;
        if (i7 != -1) {
            int[] iArr6 = this.f409g;
            iArr6[i11] = iArr6[i7];
            iArr6[i7] = i11;
        } else {
            this.f409g[i11] = this.f411i;
            this.f411i = i11;
        }
        iVar.f470m++;
        iVar.a(this.f404b);
        int i15 = this.f403a + 1;
        this.f403a = i15;
        if (!this.f413k) {
            this.f412j++;
        }
        int[] iArr7 = this.f408f;
        if (i15 >= iArr7.length) {
            this.f413k = true;
        }
        if (this.f412j >= iArr7.length) {
            this.f413k = true;
            this.f412j = iArr7.length - 1;
        }
    }

    @Override // F.b.a
    public boolean e(i iVar) {
        int i5 = this.f411i;
        if (i5 == -1) {
            return false;
        }
        for (int i6 = 0; i5 != -1 && i6 < this.f403a; i6++) {
            if (this.f408f[i5] == iVar.f460c) {
                return true;
            }
            i5 = this.f409g[i5];
        }
        return false;
    }

    @Override // F.b.a
    public i f(int i5) {
        int i6 = this.f411i;
        for (int i7 = 0; i6 != -1 && i7 < this.f403a; i7++) {
            if (i7 == i5) {
                return this.f405c.f423d[this.f408f[i6]];
            }
            i6 = this.f409g[i6];
        }
        return null;
    }

    @Override // F.b.a
    public void g() {
        int i5 = this.f411i;
        for (int i6 = 0; i5 != -1 && i6 < this.f403a; i6++) {
            float[] fArr = this.f410h;
            fArr[i5] = fArr[i5] * (-1.0f);
            i5 = this.f409g[i5];
        }
    }

    @Override // F.b.a
    public float h(int i5) {
        int i6 = this.f411i;
        for (int i7 = 0; i6 != -1 && i7 < this.f403a; i7++) {
            if (i7 == i5) {
                return this.f410h[i6];
            }
            i6 = this.f409g[i6];
        }
        return 0.0f;
    }

    @Override // F.b.a
    public void i(i iVar, float f5, boolean z5) {
        float f6 = f402l;
        if (f5 <= (-f6) || f5 >= f6) {
            int i5 = this.f411i;
            if (i5 == -1) {
                this.f411i = 0;
                this.f410h[0] = f5;
                this.f408f[0] = iVar.f460c;
                this.f409g[0] = -1;
                iVar.f470m++;
                iVar.a(this.f404b);
                this.f403a++;
                if (this.f413k) {
                    return;
                }
                int i6 = this.f412j + 1;
                this.f412j = i6;
                int[] iArr = this.f408f;
                if (i6 >= iArr.length) {
                    this.f413k = true;
                    this.f412j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i7 = -1;
            for (int i8 = 0; i5 != -1 && i8 < this.f403a; i8++) {
                int i9 = this.f408f[i5];
                int i10 = iVar.f460c;
                if (i9 == i10) {
                    float[] fArr = this.f410h;
                    float f7 = fArr[i5] + f5;
                    float f8 = f402l;
                    if (f7 > (-f8) && f7 < f8) {
                        f7 = 0.0f;
                    }
                    fArr[i5] = f7;
                    if (f7 == 0.0f) {
                        if (i5 == this.f411i) {
                            this.f411i = this.f409g[i5];
                        } else {
                            int[] iArr2 = this.f409g;
                            iArr2[i7] = iArr2[i5];
                        }
                        if (z5) {
                            iVar.c(this.f404b);
                        }
                        if (this.f413k) {
                            this.f412j = i5;
                        }
                        iVar.f470m--;
                        this.f403a--;
                        return;
                    }
                    return;
                }
                if (i9 < i10) {
                    i7 = i5;
                }
                i5 = this.f409g[i5];
            }
            int i11 = this.f412j;
            int i12 = i11 + 1;
            if (this.f413k) {
                int[] iArr3 = this.f408f;
                if (iArr3[i11] != -1) {
                    i11 = iArr3.length;
                }
            } else {
                i11 = i12;
            }
            int[] iArr4 = this.f408f;
            if (i11 >= iArr4.length && this.f403a < iArr4.length) {
                int i13 = 0;
                while (true) {
                    int[] iArr5 = this.f408f;
                    if (i13 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i13] == -1) {
                        i11 = i13;
                        break;
                    }
                    i13++;
                }
            }
            int[] iArr6 = this.f408f;
            if (i11 >= iArr6.length) {
                i11 = iArr6.length;
                int i14 = this.f406d * 2;
                this.f406d = i14;
                this.f413k = false;
                this.f412j = i11 - 1;
                this.f410h = Arrays.copyOf(this.f410h, i14);
                this.f408f = Arrays.copyOf(this.f408f, this.f406d);
                this.f409g = Arrays.copyOf(this.f409g, this.f406d);
            }
            this.f408f[i11] = iVar.f460c;
            this.f410h[i11] = f5;
            if (i7 != -1) {
                int[] iArr7 = this.f409g;
                iArr7[i11] = iArr7[i7];
                iArr7[i7] = i11;
            } else {
                this.f409g[i11] = this.f411i;
                this.f411i = i11;
            }
            iVar.f470m++;
            iVar.a(this.f404b);
            this.f403a++;
            if (!this.f413k) {
                this.f412j++;
            }
            int i15 = this.f412j;
            int[] iArr8 = this.f408f;
            if (i15 >= iArr8.length) {
                this.f413k = true;
                this.f412j = iArr8.length - 1;
            }
        }
    }

    @Override // F.b.a
    public final float j(i iVar) {
        int i5 = this.f411i;
        for (int i6 = 0; i5 != -1 && i6 < this.f403a; i6++) {
            if (this.f408f[i5] == iVar.f460c) {
                return this.f410h[i5];
            }
            i5 = this.f409g[i5];
        }
        return 0.0f;
    }

    @Override // F.b.a
    public void k(float f5) {
        int i5 = this.f411i;
        for (int i6 = 0; i5 != -1 && i6 < this.f403a; i6++) {
            float[] fArr = this.f410h;
            fArr[i5] = fArr[i5] / f5;
            i5 = this.f409g[i5];
        }
    }

    public String toString() {
        int i5 = this.f411i;
        String str = "";
        for (int i6 = 0; i5 != -1 && i6 < this.f403a; i6++) {
            str = ((str + " -> ") + this.f410h[i5] + " : ") + this.f405c.f423d[this.f408f[i5]];
            i5 = this.f409g[i5];
        }
        return str;
    }
}
