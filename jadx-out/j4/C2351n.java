package j4;

/* renamed from: j4.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2351n extends j4.AbstractC2347j {

    /* renamed from: c, reason: collision with root package name */
    private final transient j4.AbstractC2346i f26054c;

    /* renamed from: d, reason: collision with root package name */
    private final transient java.lang.Object[] f26055d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f26056e;

    C2351n(j4.AbstractC2346i abstractC2346i, java.lang.Object[] objArr, int i9, int i10) {
        this.f26054c = abstractC2346i;
        this.f26055d = objArr;
        this.f26056e = i10;
    }

    @Override // j4.AbstractC2340c
    final int b(java.lang.Object[] objArr, int i9) {
        return f().b(objArr, 0);
    }

    @Override // j4.AbstractC2340c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object obj) {
        if (obj instanceof java.util.Map.Entry) {
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            java.lang.Object key = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (value != null && value.equals(this.f26054c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // j4.AbstractC2347j
    final j4.AbstractC2343f g() {
        return new j4.C2350m(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ java.util.Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26056e;
    }
}
