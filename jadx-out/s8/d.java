package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class d extends s8.j {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f30751a;

    public d(long j9) {
        this.f30751a = java.math.BigInteger.valueOf(j9).toByteArray();
    }

    @Override // s8.j
    boolean c(s8.j jVar) {
        if (jVar instanceof s8.d) {
            return J8.a.a(this.f30751a, ((s8.d) jVar).f30751a);
        }
        return false;
    }

    @Override // s8.j
    void d(s8.h hVar) {
        hVar.d(2, this.f30751a);
    }

    @Override // s8.j
    int e() {
        return s8.q.a(this.f30751a.length) + 1 + this.f30751a.length;
    }

    public java.math.BigInteger g() {
        return new java.math.BigInteger(this.f30751a);
    }

    @Override // s8.j, s8.e
    public int hashCode() {
        int i9 = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f30751a;
            if (i9 == bArr.length) {
                return i10;
            }
            i10 ^= (bArr[i9] & 255) << (i9 % 4);
            i9++;
        }
    }

    public java.lang.String toString() {
        return g().toString();
    }

    public d(java.math.BigInteger bigInteger) {
        this.f30751a = bigInteger.toByteArray();
    }
}
