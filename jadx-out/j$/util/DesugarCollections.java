package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class DesugarCollections {
    public static <T> java.util.Set<T> unmodifiableSet(java.util.Set<? extends T> set) {
        return new j$.util.C2283u(set);
    }

    public static <T> java.util.List<T> unmodifiableList(java.util.List<? extends T> list) {
        if (!(list instanceof java.util.RandomAccess)) {
            return new j$.util.C2149n(list);
        }
        return new j$.util.C2282t(list);
    }

    public static <K, V> java.util.Map<K, V> unmodifiableMap(java.util.Map<? extends K, ? extends V> map) {
        return new j$.util.C2153s(map);
    }

    public static <T> java.util.Set<T> synchronizedSet(java.util.Set<T> set) {
        return new j$.util.C2145j(set);
    }

    public static <T> java.util.Set<T> bridge_synchronizedSet(java.util.Set<T> set, java.lang.Object obj) {
        return new j$.util.C2145j(set, obj);
    }

    public static <T> java.util.List<T> synchronizedList(java.util.List<T> list) {
        if (!(list instanceof java.util.RandomAccess)) {
            return new j$.util.C2142g(list);
        }
        return new j$.util.C2144i(list);
    }

    public static <K, V> java.util.Map<K, V> synchronizedMap(java.util.Map<K, V> map) {
        return new j$.util.C2143h(map);
    }
}
