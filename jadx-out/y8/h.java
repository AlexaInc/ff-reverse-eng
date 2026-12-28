package y8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class h extends s8.e implements y8.j {

    /* renamed from: a, reason: collision with root package name */
    private s8.f f32922a;

    /* renamed from: b, reason: collision with root package name */
    private s8.j f32923b;

    public h(java.math.BigInteger bigInteger) {
        this.f32922a = y8.j.f32932G;
        this.f32923b = new s8.d(bigInteger);
    }

    @Override // s8.e, s8.b
    public s8.j b() {
        s8.c cVar = new s8.c();
        cVar.a(this.f32922a);
        cVar.a(this.f32923b);
        return new s8.o(cVar);
    }

    public h(int i9, int i10) {
        this(i9, i10, 0, 0);
    }

    public h(int i9, int i10, int i11, int i12) {
        this.f32922a = y8.j.f32934H;
        s8.c cVar = new s8.c();
        cVar.a(new s8.d(i9));
        if (i11 == 0) {
            if (i12 == 0) {
                cVar.a(y8.j.f32938J);
                cVar.a(new s8.d(i10));
            } else {
                throw new java.lang.IllegalArgumentException("inconsistent k values");
            }
        } else if (i11 > i10 && i12 > i11) {
            cVar.a(y8.j.f32940K);
            s8.c cVar2 = new s8.c();
            cVar2.a(new s8.d(i10));
            cVar2.a(new s8.d(i11));
            cVar2.a(new s8.d(i12));
            cVar.a(new s8.o(cVar2));
        } else {
            throw new java.lang.IllegalArgumentException("inconsistent k values");
        }
        this.f32923b = new s8.o(cVar);
    }
}
