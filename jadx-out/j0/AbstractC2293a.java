package j0;

/* renamed from: j0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2293a {
    public static final java.util.Set a(java.util.Set set) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "set");
        java.util.Set unmodifiableSet = j$.util.DesugarCollections.unmodifiableSet(kotlin.collections.CollectionsKt.q0(set));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(set.toSet())");
        return unmodifiableSet;
    }

    public static final java.util.Map b(java.util.Map map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
        java.util.Map unmodifiableMap = j$.util.DesugarCollections.unmodifiableMap(map);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }
}
