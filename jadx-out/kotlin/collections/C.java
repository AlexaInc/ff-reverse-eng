package kotlin.collections;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class C implements java.util.Map, java.io.Serializable, H7.a {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.collections.C f27334a = new kotlin.collections.C();
    private static final long serialVersionUID = 8246714829545688274L;

    private C() {
    }

    private final java.lang.Object readResolve() {
        return f27334a;
    }

    public boolean c(java.lang.Void value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        return false;
    }

    @Override // java.util.Map
    public void clear() {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(java.lang.Object obj) {
        if (obj instanceof java.lang.Void) {
            return c((java.lang.Void) obj);
        }
        return false;
    }

    @Override // java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public java.lang.Void get(java.lang.Object obj) {
        return null;
    }

    public java.util.Set e() {
        return kotlin.collections.D.f27336a;
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Set entrySet() {
        return e();
    }

    @Override // java.util.Map
    public boolean equals(java.lang.Object obj) {
        return (obj instanceof java.util.Map) && ((java.util.Map) obj).isEmpty();
    }

    public java.util.Set f() {
        return kotlin.collections.D.f27336a;
    }

    public int g() {
        return 0;
    }

    public java.util.Collection h() {
        return kotlin.collections.B.f27333a;
    }

    @Override // java.util.Map
    public int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public java.lang.Void remove(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Set keySet() {
        return f();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(java.util.Map map) {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return g();
    }

    public java.lang.String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Collection values() {
        return h();
    }
}
