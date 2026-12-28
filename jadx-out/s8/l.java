package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class l extends s8.a {
    public l(byte[] bArr, int i9) {
        super(bArr, i9);
    }

    @Override // s8.j
    void d(s8.h hVar) {
        byte[] g9 = s8.a.g(this.f30748a, this.f30749b);
        int length = g9.length;
        byte[] bArr = new byte[length + 1];
        bArr[0] = (byte) j();
        java.lang.System.arraycopy(g9, 0, bArr, 1, length);
        hVar.d(3, bArr);
    }

    @Override // s8.j
    int e() {
        return s8.q.a(this.f30748a.length + 1) + 1 + this.f30748a.length + 1;
    }

    public l(byte[] bArr) {
        this(bArr, 0);
    }
}
