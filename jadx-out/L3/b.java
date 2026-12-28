package L3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b implements L3.a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f2076a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Set f2077b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Set f2078c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2079d;

    protected b(java.lang.String str, int i9) {
        this.f2076a = (java.lang.String) z3.AbstractC3519k.m(str, "fieldName");
        this.f2077b = java.util.Collections.singleton(str);
        this.f2078c = java.util.Collections.EMPTY_SET;
        this.f2079d = i9;
    }

    @Override // L3.a
    public final java.lang.Object a(android.os.Bundle bundle) {
        z3.AbstractC3519k.m(bundle, "bundle");
        if (bundle.get(this.f2076a) != null) {
            return b(bundle);
        }
        return null;
    }

    protected abstract java.lang.Object b(android.os.Bundle bundle);

    @Override // L3.a
    public final java.lang.String getName() {
        return this.f2076a;
    }

    public java.lang.String toString() {
        return this.f2076a;
    }

    protected b(java.lang.String str, java.util.Collection collection, java.util.Collection collection2, int i9) {
        this.f2076a = (java.lang.String) z3.AbstractC3519k.m(str, "fieldName");
        this.f2077b = j$.util.DesugarCollections.unmodifiableSet(new java.util.HashSet(collection));
        this.f2078c = j$.util.DesugarCollections.unmodifiableSet(new java.util.HashSet(collection2));
        this.f2079d = i9;
    }
}
