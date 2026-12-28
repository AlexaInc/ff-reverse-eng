package u7;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: u7.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3330b {
    public static int a(java.lang.Comparable comparable, java.lang.Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static int b(java.lang.Object obj, java.lang.Object obj2, kotlin.jvm.functions.Function1... selectors) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(selectors, "selectors");
        if (selectors.length > 0) {
            return c(obj, obj2, selectors);
        }
        throw new java.lang.IllegalArgumentException("Failed requirement.");
    }

    private static final int c(java.lang.Object obj, java.lang.Object obj2, kotlin.jvm.functions.Function1[] function1Arr) {
        for (kotlin.jvm.functions.Function1 function1 : function1Arr) {
            int a9 = a((java.lang.Comparable) function1.invoke(obj), (java.lang.Comparable) function1.invoke(obj2));
            if (a9 != 0) {
                return a9;
            }
        }
        return 0;
    }

    public static java.util.Comparator d() {
        u7.e eVar = u7.e.f30998a;
        kotlin.jvm.internal.Intrinsics.d(eVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return eVar;
    }
}
