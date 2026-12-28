package G;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j extends G.e implements G.i {

    /* renamed from: w0, reason: collision with root package name */
    public G.e[] f1060w0 = new G.e[4];

    /* renamed from: x0, reason: collision with root package name */
    public int f1061x0 = 0;

    @Override // G.i
    public void a() {
        this.f1061x0 = 0;
        java.util.Arrays.fill(this.f1060w0, (java.lang.Object) null);
    }

    @Override // G.i
    public void b(G.e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i9 = this.f1061x0 + 1;
        G.e[] eVarArr = this.f1060w0;
        if (i9 > eVarArr.length) {
            this.f1060w0 = (G.e[]) java.util.Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        G.e[] eVarArr2 = this.f1060w0;
        int i10 = this.f1061x0;
        eVarArr2[i10] = eVar;
        this.f1061x0 = i10 + 1;
    }

    @Override // G.i
    public void c(G.f fVar) {
    }
}
