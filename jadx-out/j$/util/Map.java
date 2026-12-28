package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface Map<K, V> {
    V compute(K k9, java.util.function.BiFunction<? super K, ? super V, ? extends V> biFunction);

    V computeIfAbsent(K k9, java.util.function.Function<? super K, ? extends V> function);

    V computeIfPresent(K k9, java.util.function.BiFunction<? super K, ? super V, ? extends V> biFunction);

    void forEach(java.util.function.BiConsumer<? super K, ? super V> biConsumer);

    V getOrDefault(java.lang.Object obj, V v9);

    V merge(K k9, V v9, java.util.function.BiFunction<? super V, ? super V, ? extends V> biFunction);

    V putIfAbsent(K k9, V v9);

    boolean remove(java.lang.Object obj, java.lang.Object obj2);

    V replace(K k9, V v9);

    boolean replace(K k9, V v9, V v10);

    void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> biFunction);

    /* renamed from: j$.util.Map$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static java.lang.Object $default$getOrDefault(java.util.Map map, java.lang.Object obj, java.lang.Object obj2) {
            java.lang.Object obj3 = map.get(obj);
            return (obj3 != null || map.containsKey(obj)) ? obj3 : obj2;
        }

        public static void $default$forEach(java.util.Map map, java.util.function.BiConsumer biConsumer) {
            j$.util.Objects.requireNonNull(biConsumer);
            for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
                try {
                    biConsumer.accept(entry.getKey(), entry.getValue());
                } catch (java.lang.IllegalStateException e9) {
                    throw new java.util.ConcurrentModificationException(e9);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void $default$replaceAll(java.util.Map map, java.util.function.BiFunction biFunction) {
            j$.util.Objects.requireNonNull(biFunction);
            for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
                try {
                    try {
                        entry.setValue(biFunction.apply(entry.getKey(), entry.getValue()));
                    } catch (java.lang.IllegalStateException e9) {
                        throw new java.util.ConcurrentModificationException(e9);
                    }
                } catch (java.lang.IllegalStateException e10) {
                    throw new java.util.ConcurrentModificationException(e10);
                }
            }
        }

        public static java.lang.Object $default$putIfAbsent(java.util.Map map, java.lang.Object obj, java.lang.Object obj2) {
            java.lang.Object obj3 = map.get(obj);
            return obj3 == null ? map.put(obj, obj2) : obj3;
        }

        public static boolean $default$remove(java.util.Map map, java.lang.Object obj, java.lang.Object obj2) {
            java.lang.Object obj3 = map.get(obj);
            if (!j$.util.Objects.equals(obj3, obj2)) {
                return false;
            }
            if (obj3 == null && !map.containsKey(obj)) {
                return false;
            }
            map.remove(obj);
            return true;
        }

        public static boolean $default$replace(java.util.Map map, java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
            java.lang.Object obj4 = map.get(obj);
            if (!j$.util.Objects.equals(obj4, obj2)) {
                return false;
            }
            if (obj4 == null && !map.containsKey(obj)) {
                return false;
            }
            map.put(obj, obj3);
            return true;
        }

        public static java.lang.Object $default$replace(java.util.Map map, java.lang.Object obj, java.lang.Object obj2) {
            java.lang.Object obj3 = map.get(obj);
            return (obj3 != null || map.containsKey(obj)) ? map.put(obj, obj2) : obj3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static java.lang.Object $default$computeIfAbsent(java.util.Map map, java.lang.Object obj, java.util.function.Function function) {
            java.lang.Object apply;
            j$.util.Objects.requireNonNull(function);
            java.lang.Object obj2 = map.get(obj);
            if (obj2 != null || (apply = function.apply(obj)) == null) {
                return obj2;
            }
            map.put(obj, apply);
            return apply;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static java.lang.Object $default$computeIfPresent(java.util.Map map, java.lang.Object obj, java.util.function.BiFunction biFunction) {
            j$.util.Objects.requireNonNull(biFunction);
            java.lang.Object obj2 = map.get(obj);
            if (obj2 != null) {
                java.lang.Object apply = biFunction.apply(obj, obj2);
                if (apply != null) {
                    map.put(obj, apply);
                    return apply;
                }
                map.remove(obj);
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static java.lang.Object $default$compute(java.util.Map map, java.lang.Object obj, java.util.function.BiFunction biFunction) {
            j$.util.Objects.requireNonNull(biFunction);
            java.lang.Object obj2 = map.get(obj);
            java.lang.Object apply = biFunction.apply(obj, obj2);
            if (apply == null) {
                if (obj2 == null && !map.containsKey(obj)) {
                    return null;
                }
                map.remove(obj);
                return null;
            }
            map.put(obj, apply);
            return apply;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static java.lang.Object $default$merge(java.util.Map map, java.lang.Object obj, java.lang.Object obj2, java.util.function.BiFunction biFunction) {
            j$.util.Objects.requireNonNull(biFunction);
            j$.util.Objects.requireNonNull(obj2);
            java.lang.Object obj3 = map.get(obj);
            if (obj3 != null) {
                obj2 = biFunction.apply(obj3, obj2);
            }
            if (obj2 == null) {
                map.remove(obj);
                return obj2;
            }
            map.put(obj, obj2);
            return obj2;
        }
    }
}
