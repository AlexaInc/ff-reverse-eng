package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class ModelUtils {
    private ModelUtils() {
    }

    public static <T> java.util.List<T> getSafeList(java.util.List<T> list) {
        return list == null ? java.util.Collections.EMPTY_LIST : j$.util.DesugarCollections.unmodifiableList(list);
    }

    public static <K, V> java.util.Map<K, V> getSafeMap(java.util.Map<K, V> map) {
        return map == null ? java.util.Collections.EMPTY_MAP : j$.util.DesugarCollections.unmodifiableMap(map);
    }
}
