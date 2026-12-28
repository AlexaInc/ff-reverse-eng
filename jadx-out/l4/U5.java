package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class U5 extends l4.Q5 {

    /* renamed from: c, reason: collision with root package name */
    private final transient l4.P5 f28020c;

    /* renamed from: d, reason: collision with root package name */
    private final transient java.lang.Object[] f28021d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f28022e;

    U5(l4.P5 p52, java.lang.Object[] objArr, int i9, int i10) {
        this.f28020c = p52;
        this.f28021d = objArr;
        this.f28022e = i10;
    }

    @Override // l4.M4
    final int b(java.lang.Object[] objArr, int i9) {
        return f().b(objArr, 0);
    }

    @Override // l4.M4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object obj) {
        if (obj instanceof java.util.Map.Entry) {
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            java.lang.Object key = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (value != null && value.equals(this.f28020c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // l4.Q5
    final l4.N5 g() {
        return new l4.T5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ java.util.Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f28022e;
    }
}
