package G7;

/* renamed from: G7.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C0491b implements java.util.Iterator, H7.a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object[] f1235a;

    /* renamed from: b, reason: collision with root package name */
    private int f1236b;

    public C0491b(java.lang.Object[] array) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        this.f1235a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1236b < this.f1235a.length;
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
        try {
            java.lang.Object[] objArr = this.f1235a;
            int i9 = this.f1236b;
            this.f1236b = i9 + 1;
            return objArr[i9];
        } catch (java.lang.ArrayIndexOutOfBoundsException e9) {
            this.f1236b--;
            throw new java.util.NoSuchElementException(e9.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
