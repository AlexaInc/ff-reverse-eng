package j4;

/* renamed from: j4.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2346i implements j$.util.Map, java.io.Serializable, java.util.Map {

    /* renamed from: a, reason: collision with root package name */
    private transient j4.AbstractC2347j f26046a;

    /* renamed from: b, reason: collision with root package name */
    private transient j4.AbstractC2347j f26047b;

    /* renamed from: c, reason: collision with root package name */
    private transient j4.AbstractC2340c f26048c;

    AbstractC2346i() {
    }

    public static j4.AbstractC2346i e(java.lang.Object obj, java.lang.Object obj2) {
        j4.X.a("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return j4.C2354q.i(1, new java.lang.Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    abstract j4.AbstractC2340c c();

    @Override // java.util.Map
    public final void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object compute(java.lang.Object obj, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object computeIfAbsent(java.lang.Object obj, java.util.function.Function function) {
        return j$.util.Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object computeIfPresent(java.lang.Object obj, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final j4.AbstractC2340c values() {
        j4.AbstractC2340c abstractC2340c = this.f26048c;
        if (abstractC2340c != null) {
            return abstractC2340c;
        }
        j4.AbstractC2340c c9 = c();
        this.f26048c = c9;
        return c9;
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof java.util.Map) {
            return entrySet().equals(((java.util.Map) obj).entrySet());
        }
        return false;
    }

    abstract j4.AbstractC2347j f();

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ void forEach(java.util.function.BiConsumer biConsumer) {
        j$.util.Map.CC.$default$forEach(this, biConsumer);
    }

    abstract j4.AbstractC2347j g();

    @Override // java.util.Map
    public abstract java.lang.Object get(java.lang.Object obj);

    @Override // j$.util.Map, java.util.Map
    public final java.lang.Object getOrDefault(java.lang.Object obj, java.lang.Object obj2) {
        java.lang.Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final j4.AbstractC2347j entrySet() {
        j4.AbstractC2347j abstractC2347j = this.f26046a;
        if (abstractC2347j != null) {
            return abstractC2347j;
        }
        j4.AbstractC2347j f9 = f();
        this.f26046a = f9;
        return f9;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return j4.r.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ java.util.Set keySet() {
        j4.AbstractC2347j abstractC2347j = this.f26047b;
        if (abstractC2347j != null) {
            return abstractC2347j;
        }
        j4.AbstractC2347j g9 = g();
        this.f26047b = g9;
        return g9;
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object merge(java.lang.Object obj, java.lang.Object obj2, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    public final java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object putIfAbsent(java.lang.Object obj, java.lang.Object obj2) {
        return j$.util.Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ boolean remove(java.lang.Object obj, java.lang.Object obj2) {
        return j$.util.Map.CC.$default$remove(this, obj, obj2);
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ java.lang.Object replace(java.lang.Object obj, java.lang.Object obj2) {
        return j$.util.Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ void replaceAll(java.util.function.BiFunction biFunction) {
        j$.util.Map.CC.$default$replaceAll(this, biFunction);
    }

    public final java.lang.String toString() {
        int size = size();
        if (size < 0) {
            throw new java.lang.IllegalArgumentException("size cannot be negative but was: " + size);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder((int) java.lang.Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z9 = true;
        for (java.util.Map.Entry entry : entrySet()) {
            if (!z9) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z9 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final java.lang.Object remove(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ boolean replace(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        return j$.util.Map.CC.$default$replace(this, obj, obj2, obj3);
    }
}
