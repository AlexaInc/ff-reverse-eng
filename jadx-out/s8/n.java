package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class n extends s8.h {
    public n(java.io.OutputStream outputStream) {
        super(outputStream);
    }

    @Override // s8.h
    public void f(s8.b bVar) {
        if (bVar == null) {
            throw new java.io.IOException("null object detected");
        }
        bVar.b().f().d(this);
    }

    @Override // s8.h
    s8.h a() {
        return this;
    }
}
