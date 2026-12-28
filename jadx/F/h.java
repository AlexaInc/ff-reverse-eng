package F;

import F.b;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h extends F.b {

    /* renamed from: g, reason: collision with root package name */
    private int f447g;

    /* renamed from: h, reason: collision with root package name */
    private i[] f448h;

    /* renamed from: i, reason: collision with root package name */
    private i[] f449i;

    /* renamed from: j, reason: collision with root package name */
    private int f450j;

    /* renamed from: k, reason: collision with root package name */
    b f451k;

    /* renamed from: l, reason: collision with root package name */
    c f452l;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f460c - iVar2.f460c;
        }
    }

    class b implements Comparable {

        /* renamed from: a, reason: collision with root package name */
        i f454a;

        /* renamed from: b, reason: collision with root package name */
        h f455b;

        public b(h hVar) {
            this.f455b = hVar;
        }

        public boolean a(i iVar, float f5) {
            boolean z5 = true;
            if (!this.f454a.f458a) {
                for (int i5 = 0; i5 < 9; i5++) {
                    float f6 = iVar.f466i[i5];
                    if (f6 != 0.0f) {
                        float f7 = f6 * f5;
                        if (Math.abs(f7) < 1.0E-4f) {
                            f7 = 0.0f;
                        }
                        this.f454a.f466i[i5] = f7;
                    } else {
                        this.f454a.f466i[i5] = 0.0f;
                    }
                }
                return true;
            }
            for (int i6 = 0; i6 < 9; i6++) {
                float[] fArr = this.f454a.f466i;
                float f8 = fArr[i6] + (iVar.f466i[i6] * f5);
                fArr[i6] = f8;
                if (Math.abs(f8) < 1.0E-4f) {
                    this.f454a.f466i[i6] = 0.0f;
                } else {
                    z5 = false;
                }
            }
            if (z5) {
                h.this.G(this.f454a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f454a = iVar;
        }

        public final boolean c() {
            for (int i5 = 8; i5 >= 0; i5--) {
                float f5 = this.f454a.f466i[i5];
                if (f5 > 0.0f) {
                    return false;
                }
                if (f5 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f454a.f460c - ((i) obj).f460c;
        }

        public final boolean d(i iVar) {
            int i5 = 8;
            while (true) {
                if (i5 < 0) {
                    break;
                }
                float f5 = iVar.f466i[i5];
                float f6 = this.f454a.f466i[i5];
                if (f6 == f5) {
                    i5--;
                } else if (f6 < f5) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f454a.f466i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f454a != null) {
                for (int i5 = 0; i5 < 9; i5++) {
                    str = str + this.f454a.f466i[i5] + " ";
                }
            }
            return str + "] " + this.f454a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f447g = 128;
        this.f448h = new i[128];
        this.f449i = new i[128];
        this.f450j = 0;
        this.f451k = new b(this);
        this.f452l = cVar;
    }

    private final void F(i iVar) {
        int i5;
        int i6 = this.f450j + 1;
        i[] iVarArr = this.f448h;
        if (i6 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f448h = iVarArr2;
            this.f449i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f448h;
        int i7 = this.f450j;
        iVarArr3[i7] = iVar;
        int i8 = i7 + 1;
        this.f450j = i8;
        if (i8 > 1 && iVarArr3[i7].f460c > iVar.f460c) {
            int i9 = 0;
            while (true) {
                i5 = this.f450j;
                if (i9 >= i5) {
                    break;
                }
                this.f449i[i9] = this.f448h[i9];
                i9++;
            }
            Arrays.sort(this.f449i, 0, i5, new a());
            for (int i10 = 0; i10 < this.f450j; i10++) {
                this.f448h[i10] = this.f449i[i10];
            }
        }
        iVar.f458a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i5 = 0;
        while (i5 < this.f450j) {
            if (this.f448h[i5] == iVar) {
                while (true) {
                    int i6 = this.f450j;
                    if (i5 >= i6 - 1) {
                        this.f450j = i6 - 1;
                        iVar.f458a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f448h;
                        int i7 = i5 + 1;
                        iVarArr[i5] = iVarArr[i7];
                        i5 = i7;
                    }
                }
            } else {
                i5++;
            }
        }
    }

    @Override // F.b
    public void C(F.b bVar, boolean z5) {
        i iVar = bVar.f414a;
        if (iVar == null) {
            return;
        }
        b.a aVar = bVar.f418e;
        int c5 = aVar.c();
        for (int i5 = 0; i5 < c5; i5++) {
            i f5 = aVar.f(i5);
            float h5 = aVar.h(i5);
            this.f451k.b(f5);
            if (this.f451k.a(iVar, h5)) {
                F(f5);
            }
            this.f415b += bVar.f415b * h5;
        }
        G(iVar);
    }

    @Override // F.b, F.d.a
    public void b(i iVar) {
        this.f451k.b(iVar);
        this.f451k.e();
        iVar.f466i[iVar.f462e] = 1.0f;
        F(iVar);
    }

    @Override // F.b, F.d.a
    public i c(d dVar, boolean[] zArr) {
        int i5 = -1;
        for (int i6 = 0; i6 < this.f450j; i6++) {
            i iVar = this.f448h[i6];
            if (!zArr[iVar.f460c]) {
                this.f451k.b(iVar);
                if (i5 == -1) {
                    if (!this.f451k.c()) {
                    }
                    i5 = i6;
                } else {
                    if (!this.f451k.d(this.f448h[i5])) {
                    }
                    i5 = i6;
                }
            }
        }
        if (i5 == -1) {
            return null;
        }
        return this.f448h[i5];
    }

    @Override // F.b, F.d.a
    public void clear() {
        this.f450j = 0;
        this.f415b = 0.0f;
    }

    @Override // F.b
    public String toString() {
        String str = " goal -> (" + this.f415b + ") : ";
        for (int i5 = 0; i5 < this.f450j; i5++) {
            this.f451k.b(this.f448h[i5]);
            str = str + this.f451k + " ";
        }
        return str;
    }
}
