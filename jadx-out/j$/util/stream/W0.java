package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class W0 implements j$.util.stream.D0 {
    @Override // j$.util.stream.D0
    public final long count() {
        return 0L;
    }

    public final void e(java.lang.Object obj) {
    }

    @Override // j$.util.stream.D0
    public /* synthetic */ j$.util.stream.D0 h(long j9, long j10, java.util.function.IntFunction intFunction) {
        return j$.util.stream.AbstractC2245s1.w(this, j9, j10, intFunction);
    }

    @Override // j$.util.stream.D0
    public final /* synthetic */ int q() {
        return 0;
    }

    @Override // j$.util.stream.D0
    public j$.util.stream.D0 b(int i9) {
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.D0
    public final java.lang.Object[] o(java.util.function.IntFunction intFunction) {
        return (java.lang.Object[]) intFunction.apply(0);
    }

    public final void r(int i9, java.lang.Object obj) {
    }
}
