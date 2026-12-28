package F;

import F.b;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j implements b.a {

    /* renamed from: n, reason: collision with root package name */
    private static float f478n = 0.001f;

    /* renamed from: a, reason: collision with root package name */
    private final int f479a = -1;

    /* renamed from: b, reason: collision with root package name */
    private int f480b = 16;

    /* renamed from: c, reason: collision with root package name */
    private int f481c = 16;

    /* renamed from: d, reason: collision with root package name */
    int[] f482d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    int[] f483e = new int[16];

    /* renamed from: f, reason: collision with root package name */
    int[] f484f = new int[16];

    /* renamed from: g, reason: collision with root package name */
    float[] f485g = new float[16];

    /* renamed from: h, reason: collision with root package name */
    int[] f486h = new int[16];

    /* renamed from: i, reason: collision with root package name */
    int[] f487i = new int[16];

    /* renamed from: j, reason: collision with root package name */
    int f488j = 0;

    /* renamed from: k, reason: collision with root package name */
    int f489k = -1;

    /* renamed from: l, reason: collision with root package name */
    private final b f490l;

    /* renamed from: m, reason: collision with root package name */
    protected final c f491m;

    j(b bVar, c cVar) {
        this.f490l = bVar;
        this.f491m = cVar;
        clear();
    }

    private void l(i iVar, int i5) {
        int[] iArr;
        int i6 = iVar.f460c % this.f481c;
        int[] iArr2 = this.f482d;
        int i7 = iArr2[i6];
        if (i7 == -1) {
            iArr2[i6] = i5;
        } else {
            while (true) {
                iArr = this.f483e;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    break;
                } else {
                    i7 = i8;
                }
            }
            iArr[i7] = i5;
        }
        this.f483e[i5] = -1;
    }

    private void m(int i5, i iVar, float f5) {
        this.f484f[i5] = iVar.f460c;
        this.f485g[i5] = f5;
        this.f486h[i5] = -1;
        this.f487i[i5] = -1;
        iVar.a(this.f490l);
        iVar.f470m++;
        this.f488j++;
    }

    private int n() {
        for (int i5 = 0; i5 < this.f480b; i5++) {
            if (this.f484f[i5] == -1) {
                return i5;
            }
        }
        return -1;
    }

    private void o() {
        int i5 = this.f480b * 2;
        this.f484f = Arrays.copyOf(this.f484f, i5);
        this.f485g = Arrays.copyOf(this.f485g, i5);
        this.f486h = Arrays.copyOf(this.f486h, i5);
        this.f487i = Arrays.copyOf(this.f487i, i5);
        this.f483e = Arrays.copyOf(this.f483e, i5);
        for (int i6 = this.f480b; i6 < i5; i6++) {
            this.f484f[i6] = -1;
            this.f483e[i6] = -1;
        }
        this.f480b = i5;
    }

    private void q(int i5, i iVar, float f5) {
        int n5 = n();
        m(n5, iVar, f5);
        if (i5 != -1) {
            this.f486h[n5] = i5;
            int[] iArr = this.f487i;
            iArr[n5] = iArr[i5];
            iArr[i5] = n5;
        } else {
            this.f486h[n5] = -1;
            if (this.f488j > 0) {
                this.f487i[n5] = this.f489k;
                this.f489k = n5;
            } else {
                this.f487i[n5] = -1;
            }
        }
        int i6 = this.f487i[n5];
        if (i6 != -1) {
            this.f486h[i6] = n5;
        }
        l(iVar, n5);
    }

    private void r(i iVar) {
        int[] iArr;
        int i5;
        int i6 = iVar.f460c;
        int i7 = i6 % this.f481c;
        int[] iArr2 = this.f482d;
        int i8 = iArr2[i7];
        if (i8 == -1) {
            return;
        }
        if (this.f484f[i8] == i6) {
            int[] iArr3 = this.f483e;
            iArr2[i7] = iArr3[i8];
            iArr3[i8] = -1;
            return;
        }
        while (true) {
            iArr = this.f483e;
            i5 = iArr[i8];
            if (i5 == -1 || this.f484f[i5] == i6) {
                break;
            } else {
                i8 = i5;
            }
        }
        if (i5 == -1 || this.f484f[i5] != i6) {
            return;
        }
        iArr[i8] = iArr[i5];
        iArr[i5] = -1;
    }

    @Override // F.b.a
    public float a(b bVar, boolean z5) {
        float j5 = j(bVar.f414a);
        b(bVar.f414a, z5);
        j jVar = (j) bVar.f418e;
        int c5 = jVar.c();
        int i5 = 0;
        int i6 = 0;
        while (i5 < c5) {
            int i7 = jVar.f484f[i6];
            if (i7 != -1) {
                i(this.f491m.f423d[i7], jVar.f485g[i6] * j5, z5);
                i5++;
            }
            i6++;
        }
        return j5;
    }

    @Override // F.b.a
    public float b(i iVar, boolean z5) {
        int p5 = p(iVar);
        if (p5 == -1) {
            return 0.0f;
        }
        r(iVar);
        float f5 = this.f485g[p5];
        if (this.f489k == p5) {
            this.f489k = this.f487i[p5];
        }
        this.f484f[p5] = -1;
        int[] iArr = this.f486h;
        int i5 = iArr[p5];
        if (i5 != -1) {
            int[] iArr2 = this.f487i;
            iArr2[i5] = iArr2[p5];
        }
        int i6 = this.f487i[p5];
        if (i6 != -1) {
            iArr[i6] = iArr[p5];
        }
        this.f488j--;
        iVar.f470m--;
        if (z5) {
            iVar.c(this.f490l);
        }
        return f5;
    }

    @Override // F.b.a
    public int c() {
        return this.f488j;
    }

    @Override // F.b.a
    public void clear() {
        int i5 = this.f488j;
        for (int i6 = 0; i6 < i5; i6++) {
            i f5 = f(i6);
            if (f5 != null) {
                f5.c(this.f490l);
            }
        }
        for (int i7 = 0; i7 < this.f480b; i7++) {
            this.f484f[i7] = -1;
            this.f483e[i7] = -1;
        }
        for (int i8 = 0; i8 < this.f481c; i8++) {
            this.f482d[i8] = -1;
        }
        this.f488j = 0;
        this.f489k = -1;
    }

    @Override // F.b.a
    public void d(i iVar, float f5) {
        float f6 = f478n;
        if (f5 > (-f6) && f5 < f6) {
            b(iVar, true);
            return;
        }
        if (this.f488j == 0) {
            m(0, iVar, f5);
            l(iVar, 0);
            this.f489k = 0;
            return;
        }
        int p5 = p(iVar);
        if (p5 != -1) {
            this.f485g[p5] = f5;
            return;
        }
        if (this.f488j + 1 >= this.f480b) {
            o();
        }
        int i5 = this.f488j;
        int i6 = this.f489k;
        int i7 = -1;
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = this.f484f[i6];
            int i10 = iVar.f460c;
            if (i9 == i10) {
                this.f485g[i6] = f5;
                return;
            }
            if (i9 < i10) {
                i7 = i6;
            }
            i6 = this.f487i[i6];
            if (i6 == -1) {
                break;
            }
        }
        q(i7, iVar, f5);
    }

    @Override // F.b.a
    public boolean e(i iVar) {
        return p(iVar) != -1;
    }

    @Override // F.b.a
    public i f(int i5) {
        int i6 = this.f488j;
        if (i6 == 0) {
            return null;
        }
        int i7 = this.f489k;
        for (int i8 = 0; i8 < i6; i8++) {
            if (i8 == i5 && i7 != -1) {
                return this.f491m.f423d[this.f484f[i7]];
            }
            i7 = this.f487i[i7];
            if (i7 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // F.b.a
    public void g() {
        int i5 = this.f488j;
        int i6 = this.f489k;
        for (int i7 = 0; i7 < i5; i7++) {
            float[] fArr = this.f485g;
            fArr[i6] = fArr[i6] * (-1.0f);
            i6 = this.f487i[i6];
            if (i6 == -1) {
                return;
            }
        }
    }

    @Override // F.b.a
    public float h(int i5) {
        int i6 = this.f488j;
        int i7 = this.f489k;
        for (int i8 = 0; i8 < i6; i8++) {
            if (i8 == i5) {
                return this.f485g[i7];
            }
            i7 = this.f487i[i7];
            if (i7 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // F.b.a
    public void i(i iVar, float f5, boolean z5) {
        float f6 = f478n;
        if (f5 <= (-f6) || f5 >= f6) {
            int p5 = p(iVar);
            if (p5 == -1) {
                d(iVar, f5);
                return;
            }
            float[] fArr = this.f485g;
            float f7 = fArr[p5] + f5;
            fArr[p5] = f7;
            float f8 = f478n;
            if (f7 <= (-f8) || f7 >= f8) {
                return;
            }
            fArr[p5] = 0.0f;
            b(iVar, z5);
        }
    }

    @Override // F.b.a
    public float j(i iVar) {
        int p5 = p(iVar);
        if (p5 != -1) {
            return this.f485g[p5];
        }
        return 0.0f;
    }

    @Override // F.b.a
    public void k(float f5) {
        int i5 = this.f488j;
        int i6 = this.f489k;
        for (int i7 = 0; i7 < i5; i7++) {
            float[] fArr = this.f485g;
            fArr[i6] = fArr[i6] / f5;
            i6 = this.f487i[i6];
            if (i6 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f488j == 0) {
            return -1;
        }
        int i5 = iVar.f460c;
        int i6 = this.f482d[i5 % this.f481c];
        if (i6 == -1) {
            return -1;
        }
        if (this.f484f[i6] == i5) {
            return i6;
        }
        do {
            i6 = this.f483e[i6];
            if (i6 == -1) {
                break;
            }
        } while (this.f484f[i6] != i5);
        if (i6 != -1 && this.f484f[i6] == i5) {
            return i6;
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i5 = this.f488j;
        for (int i6 = 0; i6 < i5; i6++) {
            i f5 = f(i6);
            if (f5 != null) {
                String str2 = str + f5 + " = " + h(i6) + " ";
                int p5 = p(f5);
                String str3 = str2 + "[p: ";
                String str4 = (this.f486h[p5] != -1 ? str3 + this.f491m.f423d[this.f484f[this.f486h[p5]]] : str3 + "none") + ", n: ";
                str = (this.f487i[p5] != -1 ? str4 + this.f491m.f423d[this.f484f[this.f487i[p5]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
