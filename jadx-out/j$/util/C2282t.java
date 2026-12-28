package j$.util;

/* renamed from: j$.util.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2282t extends j$.util.C2149n implements java.util.RandomAccess {
    private static final long serialVersionUID = -2542308836966382001L;

    @Override // j$.util.C2149n, java.util.List
    public final java.util.List subList(int i9, int i10) {
        return new j$.util.C2282t(this.f25456b.subList(i9, i10));
    }

    private java.lang.Object writeReplace() {
        return new j$.util.C2149n(this.f25456b);
    }
}
