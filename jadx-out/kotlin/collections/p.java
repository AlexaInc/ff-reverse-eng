package kotlin.collections;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class p implements java.util.Iterator, H7.a {
    public abstract char a();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ java.lang.Object next() {
        return java.lang.Character.valueOf(a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
