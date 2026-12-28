package T7;

/* renamed from: T7.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0647m {
    public static /* synthetic */ java.lang.Object b(java.lang.Object obj, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        if ((i9 & 1) != 0) {
            obj = null;
        }
        return a(obj);
    }

    public static final java.lang.Object c(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == null) {
            return a(obj2);
        }
        if (obj instanceof java.util.ArrayList) {
            kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ((java.util.ArrayList) obj).add(obj2);
            return a(obj);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return a(arrayList);
    }

    public static java.lang.Object a(java.lang.Object obj) {
        return obj;
    }
}
