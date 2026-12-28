package io.jsonwebtoken.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Maps {

    private static class HashMapBuilder<K, V> implements io.jsonwebtoken.lang.Maps.MapBuilder<K, V> {
        private final java.util.Map<K, V> data;

        private HashMapBuilder() {
            this.data = new java.util.HashMap();
        }

        @Override // io.jsonwebtoken.lang.Maps.MapBuilder
        public io.jsonwebtoken.lang.Maps.MapBuilder and(K k9, V v9) {
            this.data.put(k9, v9);
            return this;
        }

        @Override // io.jsonwebtoken.lang.Maps.MapBuilder
        public java.util.Map<K, V> build() {
            return j$.util.DesugarCollections.unmodifiableMap(this.data);
        }
    }

    public interface MapBuilder<K, V> {
        io.jsonwebtoken.lang.Maps.MapBuilder and(K k9, V v9);

        java.util.Map<K, V> build();
    }

    private Maps() {
    }

    public static <K, V> io.jsonwebtoken.lang.Maps.MapBuilder<K, V> of(K k9, V v9) {
        return new io.jsonwebtoken.lang.Maps.HashMapBuilder().and(k9, v9);
    }
}
