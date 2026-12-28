package S6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class k {
    public static final java.lang.String a(java.util.List list) {
        java.lang.String a9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        H6.m mVar = (H6.m) kotlin.collections.CollectionsKt.firstOrNull(list);
        return (mVar == null || (a9 = mVar.a()) == null) ? "" : a9;
    }

    public static final java.lang.String b(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        H6.m mVar = (H6.m) kotlin.collections.CollectionsKt.firstOrNull(list);
        if (mVar != null) {
            return mVar.b();
        }
        return null;
    }
}
