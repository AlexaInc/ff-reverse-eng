package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public j$.util.concurrent.l[] f25375a;

    /* renamed from: b, reason: collision with root package name */
    public j$.util.concurrent.l f25376b = null;

    /* renamed from: c, reason: collision with root package name */
    public j$.util.concurrent.o f25377c;

    /* renamed from: d, reason: collision with root package name */
    public j$.util.concurrent.o f25378d;

    /* renamed from: e, reason: collision with root package name */
    public int f25379e;

    /* renamed from: f, reason: collision with root package name */
    public int f25380f;

    /* renamed from: g, reason: collision with root package name */
    public int f25381g;

    /* renamed from: h, reason: collision with root package name */
    public final int f25382h;

    public p(j$.util.concurrent.l[] lVarArr, int i9, int i10, int i11) {
        this.f25375a = lVarArr;
        this.f25382h = i9;
        this.f25379e = i10;
        this.f25380f = i10;
        this.f25381g = i11;
    }

    public final j$.util.concurrent.l a() {
        j$.util.concurrent.l[] lVarArr;
        int length;
        int i9;
        j$.util.concurrent.o oVar;
        j$.util.concurrent.l lVar = this.f25376b;
        if (lVar != null) {
            lVar = lVar.f25370d;
        }
        while (lVar == null) {
            if (this.f25380f >= this.f25381g || (lVarArr = this.f25375a) == null || (length = lVarArr.length) <= (i9 = this.f25379e) || i9 < 0) {
                this.f25376b = null;
                return null;
            }
            j$.util.concurrent.l k9 = j$.util.concurrent.ConcurrentHashMap.k(lVarArr, i9);
            if (k9 == null || k9.f25367a >= 0) {
                lVar = k9;
            } else if (k9 instanceof j$.util.concurrent.g) {
                this.f25375a = ((j$.util.concurrent.g) k9).f25360e;
                j$.util.concurrent.o oVar2 = this.f25378d;
                if (oVar2 == null) {
                    oVar2 = new j$.util.concurrent.o();
                } else {
                    this.f25378d = oVar2.f25374d;
                }
                oVar2.f25373c = lVarArr;
                oVar2.f25371a = length;
                oVar2.f25372b = i9;
                oVar2.f25374d = this.f25377c;
                this.f25377c = oVar2;
                lVar = null;
            } else {
                lVar = k9 instanceof j$.util.concurrent.q ? ((j$.util.concurrent.q) k9).f25386f : null;
            }
            if (this.f25377c != null) {
                while (true) {
                    oVar = this.f25377c;
                    if (oVar == null) {
                        break;
                    }
                    int i10 = this.f25379e;
                    int i11 = oVar.f25371a;
                    int i12 = i10 + i11;
                    this.f25379e = i12;
                    if (i12 < length) {
                        break;
                    }
                    this.f25379e = oVar.f25372b;
                    this.f25375a = oVar.f25373c;
                    oVar.f25373c = null;
                    j$.util.concurrent.o oVar3 = oVar.f25374d;
                    oVar.f25374d = this.f25378d;
                    this.f25377c = oVar3;
                    this.f25378d = oVar;
                    length = i11;
                }
                if (oVar == null) {
                    int i13 = this.f25379e + this.f25382h;
                    this.f25379e = i13;
                    if (i13 >= length) {
                        int i14 = this.f25380f + 1;
                        this.f25380f = i14;
                        this.f25379e = i14;
                    }
                }
            } else {
                int i15 = i9 + this.f25382h;
                this.f25379e = i15;
                if (i15 >= length) {
                    int i16 = this.f25380f + 1;
                    this.f25380f = i16;
                    this.f25379e = i16;
                }
            }
        }
        this.f25376b = lVar;
        return lVar;
    }
}
