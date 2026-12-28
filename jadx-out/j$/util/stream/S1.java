package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class S1 extends j$.util.stream.T1 {
    @Override // j$.util.stream.O1, java.util.function.Supplier
    public final java.lang.Object get() {
        return java.lang.Long.valueOf(this.f25631b);
    }

    @Override // j$.util.stream.N1
    public final void g(j$.util.stream.N1 n12) {
        this.f25631b += ((j$.util.stream.T1) n12).f25631b;
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        this.f25631b++;
    }
}
