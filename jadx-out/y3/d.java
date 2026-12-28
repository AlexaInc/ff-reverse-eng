package y3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    protected final com.google.android.gms.common.data.DataHolder f32867a;

    /* renamed from: b, reason: collision with root package name */
    protected int f32868b;

    /* renamed from: c, reason: collision with root package name */
    private int f32869c;

    public d(com.google.android.gms.common.data.DataHolder dataHolder, int i9) {
        this.f32867a = (com.google.android.gms.common.data.DataHolder) z3.AbstractC3519k.l(dataHolder);
        v(i9);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof y3.d) {
            y3.d dVar = (y3.d) obj;
            if (z3.AbstractC3517i.a(java.lang.Integer.valueOf(dVar.f32868b), java.lang.Integer.valueOf(this.f32868b)) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(dVar.f32869c), java.lang.Integer.valueOf(this.f32869c)) && dVar.f32867a == this.f32867a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f32868b), java.lang.Integer.valueOf(this.f32869c), this.f32867a);
    }

    protected boolean i(java.lang.String str) {
        return this.f32867a.I2(str, this.f32868b, this.f32869c);
    }

    protected float l(java.lang.String str) {
        return this.f32867a.R2(str, this.f32868b, this.f32869c);
    }

    protected int m(java.lang.String str) {
        return this.f32867a.J2(str, this.f32868b, this.f32869c);
    }

    protected long n(java.lang.String str) {
        return this.f32867a.K2(str, this.f32868b, this.f32869c);
    }

    protected java.lang.String o(java.lang.String str) {
        return this.f32867a.N2(str, this.f32868b, this.f32869c);
    }

    public boolean p(java.lang.String str) {
        return this.f32867a.P2(str);
    }

    protected boolean q(java.lang.String str) {
        return this.f32867a.Q2(str, this.f32868b, this.f32869c);
    }

    protected android.net.Uri r(java.lang.String str) {
        java.lang.String N22 = this.f32867a.N2(str, this.f32868b, this.f32869c);
        if (N22 == null) {
            return null;
        }
        return android.net.Uri.parse(N22);
    }

    protected final void v(int i9) {
        boolean z9 = false;
        if (i9 >= 0 && i9 < this.f32867a.getCount()) {
            z9 = true;
        }
        z3.AbstractC3519k.p(z9);
        this.f32868b = i9;
        this.f32869c = this.f32867a.O2(i9);
    }
}
