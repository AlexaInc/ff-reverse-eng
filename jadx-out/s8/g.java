package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class g extends s8.j implements s8.b {

    /* renamed from: a, reason: collision with root package name */
    byte[] f30755a;

    public g(byte[] bArr) {
        if (bArr == null) {
            throw new java.lang.NullPointerException("string cannot be null");
        }
        this.f30755a = bArr;
    }

    @Override // s8.j
    boolean c(s8.j jVar) {
        if (jVar instanceof s8.g) {
            return J8.a.a(this.f30755a, ((s8.g) jVar).f30755a);
        }
        return false;
    }

    @Override // s8.j
    s8.j f() {
        return new s8.m(this.f30755a);
    }

    public byte[] g() {
        return this.f30755a;
    }

    @Override // s8.j, s8.e
    public int hashCode() {
        return J8.a.h(g());
    }

    public java.lang.String toString() {
        return "#" + J8.e.b(K8.d.b(this.f30755a));
    }
}
