package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class I extends kotlin.collections.H {
    public static java.util.Map i() {
        kotlin.collections.C c9 = kotlin.collections.C.f27334a;
        kotlin.jvm.internal.Intrinsics.d(c9, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return c9;
    }

    public static java.lang.Object j(java.util.Map map, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        return kotlin.collections.G.a(map, obj);
    }

    public static java.util.HashMap k(kotlin.Pair... pairs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairs, "pairs");
        java.util.HashMap hashMap = new java.util.HashMap(kotlin.collections.H.e(pairs.length));
        q(hashMap, pairs);
        return hashMap;
    }

    public static java.util.Map l(kotlin.Pair... pairs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairs, "pairs");
        return pairs.length > 0 ? u(pairs, new java.util.LinkedHashMap(kotlin.collections.H.e(pairs.length))) : i();
    }

    public static java.util.Map m(kotlin.Pair... pairs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairs, "pairs");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.collections.H.e(pairs.length));
        q(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static final java.util.Map n(java.util.Map map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : kotlin.collections.H.g(map) : i();
    }

    public static java.util.Map o(java.util.Map map, kotlin.Pair pair) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, "pair");
        if (map.isEmpty()) {
            return kotlin.collections.H.f(pair);
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(map);
        linkedHashMap.put(pair.c(), pair.d());
        return linkedHashMap;
    }

    public static final void p(java.util.Map map, java.lang.Iterable pairs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairs, "pairs");
        java.util.Iterator it = pairs.iterator();
        while (it.hasNext()) {
            kotlin.Pair pair = (kotlin.Pair) it.next();
            map.put(pair.a(), pair.b());
        }
    }

    public static final void q(java.util.Map map, kotlin.Pair[] pairs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (kotlin.Pair pair : pairs) {
            map.put(pair.a(), pair.b());
        }
    }

    public static java.util.Map r(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof java.util.Collection)) {
            return n(s(iterable, new java.util.LinkedHashMap()));
        }
        java.util.Collection collection = (java.util.Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return i();
        }
        if (size != 1) {
            return s(iterable, new java.util.LinkedHashMap(kotlin.collections.H.e(collection.size())));
        }
        return kotlin.collections.H.f((kotlin.Pair) (iterable instanceof java.util.List ? ((java.util.List) iterable).get(0) : collection.iterator().next()));
    }

    public static final java.util.Map s(java.lang.Iterable iterable, java.util.Map destination) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        p(destination, iterable);
        return destination;
    }

    public static java.util.Map t(java.util.Map map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? v(map) : kotlin.collections.H.g(map) : i();
    }

    public static final java.util.Map u(kotlin.Pair[] pairArr, java.util.Map destination) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        q(destination, pairArr);
        return destination;
    }

    public static java.util.Map v(java.util.Map map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        return new java.util.LinkedHashMap(map);
    }
}
