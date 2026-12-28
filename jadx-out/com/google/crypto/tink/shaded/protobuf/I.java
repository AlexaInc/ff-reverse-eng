package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class I extends java.util.LinkedHashMap {

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.I f21526b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f21527a;

    static {
        com.google.crypto.tink.shaded.protobuf.I i9 = new com.google.crypto.tink.shaded.protobuf.I();
        f21526b = i9;
        i9.q();
    }

    private I() {
        this.f21527a = true;
    }

    static int c(java.util.Map map) {
        int i9 = 0;
        for (java.util.Map.Entry entry : map.entrySet()) {
            i9 += d(entry.getValue()) ^ d(entry.getKey());
        }
        return i9;
    }

    private static int d(java.lang.Object obj) {
        if (obj instanceof byte[]) {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d((byte[]) obj);
        }
        if (obj instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a) {
            throw new java.lang.UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    private static void f(java.util.Map map) {
        for (java.lang.Object obj : map.keySet()) {
            com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a(obj);
            com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a(map.get(obj));
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.I g() {
        return f21526b;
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
        return this.f21527a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        h();
        com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a(obj);
        com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(java.util.Map map) {
        h();
        f(map);
        super.putAll(map);
    }

    public void q() {
        this.f21527a = false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.lang.Object remove(java.lang.Object obj) {
        h();
        return super.remove(obj);
    }

    public void s(com.google.crypto.tink.shaded.protobuf.I i9) {
        h();
        if (i9.isEmpty()) {
            return;
        }
        putAll(i9);
    }

    public com.google.crypto.tink.shaded.protobuf.I t() {
        return isEmpty() ? new com.google.crypto.tink.shaded.protobuf.I() : new com.google.crypto.tink.shaded.protobuf.I(this);
    }

    private I(java.util.Map map) {
        super(map);
        this.f21527a = true;
    }
}
