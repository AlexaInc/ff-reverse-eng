package k4;

/* renamed from: k4.x0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2642x0 extends k4.AbstractC2500k0 {

    /* renamed from: c, reason: collision with root package name */
    private final transient k4.AbstractC2489j0 f27221c;

    /* renamed from: d, reason: collision with root package name */
    private final transient java.lang.Object[] f27222d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f27223e = 1;

    C2642x0(k4.AbstractC2489j0 abstractC2489j0, java.lang.Object[] objArr, int i9, int i10) {
        this.f27221c = abstractC2489j0;
        this.f27222d = objArr;
    }

    @Override // k4.AbstractC2412c0
    final int b(java.lang.Object[] objArr, int i9) {
        return f().b(objArr, i9);
    }

    @Override // k4.AbstractC2412c0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object obj) {
        if (obj instanceof java.util.Map.Entry) {
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            java.lang.Object key = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (value != null && value.equals(this.f27221c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // k4.AbstractC2500k0
    final k4.AbstractC2467h0 g() {
        return new k4.C2631w0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ java.util.Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f27223e;
    }
}
