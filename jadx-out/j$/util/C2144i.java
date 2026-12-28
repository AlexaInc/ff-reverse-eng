package j$.util;

/* renamed from: j$.util.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2144i extends j$.util.C2142g implements java.util.RandomAccess {
    private static final long serialVersionUID = 1530674583602358482L;

    @Override // j$.util.C2142g, java.util.List
    public final java.util.List subList(int i9, int i10) {
        j$.util.C2144i c2144i;
        synchronized (this.f25414b) {
            c2144i = new j$.util.C2144i(this.f25432c.subList(i9, i10), this.f25414b);
        }
        return c2144i;
    }

    private java.lang.Object writeReplace() {
        return new j$.util.C2142g(this.f25432c);
    }
}
