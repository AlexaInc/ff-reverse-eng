package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class MapFieldLite<K, V> extends java.util.LinkedHashMap<K, V> {
    private static final com.google.protobuf.MapFieldLite<?, ?> EMPTY_MAP_FIELD;
    private boolean isMutable;

    static {
        com.google.protobuf.MapFieldLite<?, ?> mapFieldLite = new com.google.protobuf.MapFieldLite<>();
        EMPTY_MAP_FIELD = mapFieldLite;
        mapFieldLite.makeImmutable();
    }

    private MapFieldLite() {
        this.isMutable = true;
    }

    static <K, V> int calculateHashCodeForMap(java.util.Map<K, V> map) {
        int i9 = 0;
        for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
            i9 += calculateHashCodeForObject(entry.getValue()) ^ calculateHashCodeForObject(entry.getKey());
        }
        return i9;
    }

    private static int calculateHashCodeForObject(java.lang.Object obj) {
        if (obj instanceof byte[]) {
            return com.google.protobuf.Internal.hashCode((byte[]) obj);
        }
        if (obj instanceof com.google.protobuf.Internal.EnumLite) {
            throw new java.lang.UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    private static void checkForNullKeysAndValues(java.util.Map<?, ?> map) {
        for (java.lang.Object obj : map.keySet()) {
            com.google.protobuf.Internal.checkNotNull(obj);
            com.google.protobuf.Internal.checkNotNull(map.get(obj));
        }
    }

    private static java.lang.Object copy(java.lang.Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return java.util.Arrays.copyOf(bArr, bArr.length);
    }

    public static <K, V> com.google.protobuf.MapFieldLite<K, V> emptyMapField() {
        return (com.google.protobuf.MapFieldLite<K, V>) EMPTY_MAP_FIELD;
    }

    private void ensureMutable() {
        if (!isMutable()) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static boolean equals(java.lang.Object obj, java.lang.Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? java.util.Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        ensureMutable();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        return isEmpty() ? java.util.Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return calculateHashCodeForMap(this);
    }

    public boolean isMutable() {
        return this.isMutable;
    }

    public void makeImmutable() {
        this.isMutable = false;
    }

    public void mergeFrom(com.google.protobuf.MapFieldLite<K, V> mapFieldLite) {
        ensureMutable();
        if (mapFieldLite.isEmpty()) {
            return;
        }
        putAll(mapFieldLite);
    }

    public com.google.protobuf.MapFieldLite<K, V> mutableCopy() {
        return isEmpty() ? new com.google.protobuf.MapFieldLite<>() : new com.google.protobuf.MapFieldLite<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k9, V v9) {
        ensureMutable();
        com.google.protobuf.Internal.checkNotNull(k9);
        com.google.protobuf.Internal.checkNotNull(v9);
        return (V) super.put(k9, v9);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(java.util.Map<? extends K, ? extends V> map) {
        ensureMutable();
        checkForNullKeysAndValues(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(java.lang.Object obj) {
        ensureMutable();
        return (V) super.remove(obj);
    }

    private MapFieldLite(java.util.Map<K, V> map) {
        super(map);
        this.isMutable = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> java.util.Map<K, V> copy(java.util.Map<K, V> map) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), copy(entry.getValue()));
        }
        return linkedHashMap;
    }

    static <K, V> boolean equals(java.util.Map<K, V> map, java.util.Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public V put(java.util.Map.Entry<K, V> entry) {
        return put(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(java.lang.Object obj) {
        return (obj instanceof java.util.Map) && equals((java.util.Map) this, (java.util.Map) obj);
    }
}
