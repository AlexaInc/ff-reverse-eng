package y8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class f extends s8.e {

    /* renamed from: a, reason: collision with root package name */
    private final s8.g f32917a;

    /* renamed from: b, reason: collision with root package name */
    private C8.c f32918b;

    /* renamed from: c, reason: collision with root package name */
    private C8.f f32919c;

    public f(C8.c cVar, byte[] bArr) {
        this.f32918b = cVar;
        this.f32917a = new s8.m(J8.a.c(bArr));
    }

    @Override // s8.e, s8.b
    public s8.j b() {
        return this.f32917a;
    }

    public synchronized C8.f c() {
        try {
            if (this.f32919c == null) {
                this.f32919c = this.f32918b.g(this.f32917a.g()).s();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f32919c;
    }
}
