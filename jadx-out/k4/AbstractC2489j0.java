package k4;

/* renamed from: k4.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2489j0 implements j$.util.Map, java.io.Serializable, java.util.Map {

    /* renamed from: a, reason: collision with root package name */
    private transient k4.AbstractC2500k0 f27064a;

    /* renamed from: b, reason: collision with root package name */
    private transient k4.AbstractC2500k0 f27065b;

    /* renamed from: c, reason: collision with root package name */
    private transient k4.AbstractC2412c0 f27066c;

    AbstractC2489j0() {
    }

    public static k4.AbstractC2489j0 e(java.lang.Object obj, java.lang.Object obj2) {
        k4.L.b("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return k4.A0.i(1, new java.lang.Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    abstract k4.AbstractC2412c0 c();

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
    public final k4.AbstractC2412c0 values() {
        k4.AbstractC2412c0 abstractC2412c0 = this.f27066c;
        if (abstractC2412c0 != null) {
            return abstractC2412c0;
        }
        k4.AbstractC2412c0 c9 = c();
        this.f27066c = c9;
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

    abstract k4.AbstractC2500k0 f();

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ void forEach(java.util.function.BiConsumer biConsumer) {
        j$.util.Map.CC.$default$forEach(this, biConsumer);
    }

    abstract k4.AbstractC2500k0 g();

    public abstract java.lang.Object get(java.lang.Object obj);

    @Override // j$.util.Map, java.util.Map
    public final java.lang.Object getOrDefault(java.lang.Object obj, java.lang.Object obj2) {
        java.lang.Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final k4.AbstractC2500k0 entrySet() {
        k4.AbstractC2500k0 abstractC2500k0 = this.f27064a;
        if (abstractC2500k0 != null) {
            return abstractC2500k0;
        }
        k4.AbstractC2500k0 f9 = f();
        this.f27064a = f9;
        return f9;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return k4.C0.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ java.util.Set keySet() {
        k4.AbstractC2500k0 abstractC2500k0 = this.f27065b;
        if (abstractC2500k0 != null) {
            return abstractC2500k0;
        }
        k4.AbstractC2500k0 g9 = g();
        this.f27065b = g9;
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
        k4.L.a(size, "size");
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
