package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class M implements j$.util.Map, java.io.Serializable, java.util.Map {

    /* renamed from: a, reason: collision with root package name */
    private transient com.google.android.gms.internal.play_billing.N f18325a;

    /* renamed from: b, reason: collision with root package name */
    private transient com.google.android.gms.internal.play_billing.N f18326b;

    /* renamed from: c, reason: collision with root package name */
    private transient com.google.android.gms.internal.play_billing.G f18327c;

    M() {
    }

    public static com.google.android.gms.internal.play_billing.M e(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5, java.lang.Object obj6) {
        com.google.android.gms.internal.play_billing.E.a("com.android.vending.billing.PURCHASES_UPDATED", obj2);
        com.google.android.gms.internal.play_billing.E.a("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", obj4);
        com.google.android.gms.internal.play_billing.E.a("com.android.vending.billing.ALTERNATIVE_BILLING", obj6);
        return com.google.android.gms.internal.play_billing.X.i(3, new java.lang.Object[]{"com.android.vending.billing.PURCHASES_UPDATED", obj2, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", obj4, "com.android.vending.billing.ALTERNATIVE_BILLING", obj6}, null);
    }

    abstract com.google.android.gms.internal.play_billing.G c();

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
    public final com.google.android.gms.internal.play_billing.G values() {
        com.google.android.gms.internal.play_billing.G g9 = this.f18327c;
        if (g9 != null) {
            return g9;
        }
        com.google.android.gms.internal.play_billing.G c9 = c();
        this.f18327c = c9;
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

    abstract com.google.android.gms.internal.play_billing.N f();

    @Override // j$.util.Map, java.util.Map
    public /* synthetic */ void forEach(java.util.function.BiConsumer biConsumer) {
        j$.util.Map.CC.$default$forEach(this, biConsumer);
    }

    abstract com.google.android.gms.internal.play_billing.N g();

    @Override // java.util.Map
    public abstract java.lang.Object get(java.lang.Object obj);

    @Override // j$.util.Map, java.util.Map
    public final java.lang.Object getOrDefault(java.lang.Object obj, java.lang.Object obj2) {
        java.lang.Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final com.google.android.gms.internal.play_billing.N entrySet() {
        com.google.android.gms.internal.play_billing.N n9 = this.f18325a;
        if (n9 != null) {
            return n9;
        }
        com.google.android.gms.internal.play_billing.N f9 = f();
        this.f18325a = f9;
        return f9;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return com.google.android.gms.internal.play_billing.Y.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ java.util.Set keySet() {
        com.google.android.gms.internal.play_billing.N n9 = this.f18326b;
        if (n9 != null) {
            return n9;
        }
        com.google.android.gms.internal.play_billing.N g9 = g();
        this.f18326b = g9;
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
