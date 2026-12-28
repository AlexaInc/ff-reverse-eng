package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class H extends kotlin.collections.G {
    public static java.util.Map b(java.util.Map builder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builder, "builder");
        return ((t7.C3301d) builder).m();
    }

    public static java.util.Map c() {
        return new t7.C3301d();
    }

    public static java.util.Map d(int i9) {
        return new t7.C3301d(i9);
    }

    public static int e(int i9) {
        return i9 < 0 ? i9 : i9 < 3 ? i9 + 1 : i9 < 1073741824 ? (int) ((i9 / 0.75f) + 1.0f) : com.google.protobuf.Reader.READ_DONE;
    }

    public static java.util.Map f(kotlin.Pair pair) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, "pair");
        java.util.Map singletonMap = java.util.Collections.singletonMap(pair.c(), pair.d());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    public static final java.util.Map g(java.util.Map map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        java.util.Map.Entry entry = (java.util.Map.Entry) map.entrySet().iterator().next();
        java.util.Map singletonMap = java.util.Collections.singletonMap(entry.getKey(), entry.getValue());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(singletonMap, "with(...)");
        return singletonMap;
    }

    public static java.util.SortedMap h(java.util.Map map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        return new java.util.TreeMap(map);
    }
}
