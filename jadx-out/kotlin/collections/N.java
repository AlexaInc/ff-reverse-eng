package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class N extends kotlin.collections.M {
    public static java.util.Set e() {
        return kotlin.collections.D.f27336a;
    }

    public static java.util.HashSet f(java.lang.Object... elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return (java.util.HashSet) kotlin.collections.C2705n.Q(elements, new java.util.HashSet(kotlin.collections.H.e(elements.length)));
    }

    public static java.util.Set g(java.lang.Object... elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return (java.util.Set) kotlin.collections.C2705n.Q(elements, new java.util.LinkedHashSet(kotlin.collections.H.e(elements.length)));
    }

    public static final java.util.Set h(java.util.Set set) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : kotlin.collections.M.d(set.iterator().next()) : e();
    }

    public static java.util.Set i(java.lang.Object... elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return kotlin.collections.C2705n.U(elements);
    }
}
