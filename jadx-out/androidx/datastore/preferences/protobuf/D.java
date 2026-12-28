package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class D extends java.util.LinkedHashMap {

    /* renamed from: b, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.D f9393b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f9394a;

    static {
        androidx.datastore.preferences.protobuf.D d9 = new androidx.datastore.preferences.protobuf.D();
        f9393b = d9;
        d9.q();
    }

    private D() {
        this.f9394a = true;
    }

    static int c(java.util.Map map) {
        int i9 = 0;
        for (java.util.Map.Entry entry : map.entrySet()) {
            i9 += d(entry.getValue()) ^ d(entry.getKey());
        }
        return i9;
    }

    private static int d(java.lang.Object obj) {
        return obj instanceof byte[] ? androidx.datastore.preferences.protobuf.AbstractC0829u.d((byte[]) obj) : obj.hashCode();
    }

    private static void f(java.util.Map map) {
        for (java.lang.Object obj : map.keySet()) {
            androidx.datastore.preferences.protobuf.AbstractC0829u.a(obj);
            androidx.datastore.preferences.protobuf.AbstractC0829u.a(map.get(obj));
        }
    }

    public static androidx.datastore.preferences.protobuf.D g() {
        return f9393b;
    }

    private void h() {
        if (!p()) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static boolean j(java.lang.Object obj, java.lang.Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? java.util.Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    static boolean k(java.util.Map map, java.util.Map map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (java.util.Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !j(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.util.Set entrySet() {
        return isEmpty() ? java.util.Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(java.lang.Object obj) {
        return (obj instanceof java.util.Map) && k(this, (java.util.Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return c(this);
    }

    public boolean p() {
        return this.f9394a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        h();
        androidx.datastore.preferences.protobuf.AbstractC0829u.a(obj);
        androidx.datastore.preferences.protobuf.AbstractC0829u.a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(java.util.Map map) {
        h();
        f(map);
        super.putAll(map);
    }

    public void q() {
        this.f9394a = false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.lang.Object remove(java.lang.Object obj) {
        h();
        return super.remove(obj);
    }

    public void s(androidx.datastore.preferences.protobuf.D d9) {
        h();
        if (d9.isEmpty()) {
            return;
        }
        putAll(d9);
    }

    public androidx.datastore.preferences.protobuf.D t() {
        return isEmpty() ? new androidx.datastore.preferences.protobuf.D() : new androidx.datastore.preferences.protobuf.D(this);
    }

    private D(java.util.Map map) {
        super(map);
        this.f9394a = true;
    }
}
