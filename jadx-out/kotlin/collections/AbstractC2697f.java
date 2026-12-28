package kotlin.collections;

/* renamed from: kotlin.collections.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC2697f extends java.util.AbstractList implements java.util.List, H7.b {
    protected AbstractC2697f() {
    }

    public abstract int b();

    public abstract java.lang.Object c(int i9);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ java.lang.Object remove(int i9) {
        return c(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return b();
    }
}
