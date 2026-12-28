package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private java.io.OutputStream f30756a;

    public h(java.io.OutputStream outputStream) {
        this.f30756a = outputStream;
    }

    s8.h a() {
        return new s8.n(this.f30756a);
    }

    void b(int i9) {
        this.f30756a.write(i9);
    }

    void c(byte[] bArr) {
        this.f30756a.write(bArr);
    }

    void d(int i9, byte[] bArr) {
        b(i9);
        e(bArr.length);
        c(bArr);
    }

    void e(int i9) {
        if (i9 <= 127) {
            b((byte) i9);
            return;
        }
        int i10 = i9;
        int i11 = 1;
        while (true) {
            i10 >>>= 8;
            if (i10 == 0) {
                break;
            } else {
                i11++;
            }
        }
        b((byte) (i11 | 128));
        for (int i12 = (i11 - 1) * 8; i12 >= 0; i12 -= 8) {
            b((byte) (i9 >> i12));
        }
    }

    public void f(s8.b bVar) {
        if (bVar == null) {
            throw new java.io.IOException("null object detected");
        }
        bVar.b().d(this);
    }
}
