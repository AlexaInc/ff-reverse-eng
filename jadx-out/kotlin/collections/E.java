package kotlin.collections;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class E implements java.util.Iterator, H7.a {
    public abstract int a();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ java.lang.Object next() {
        return java.lang.Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
