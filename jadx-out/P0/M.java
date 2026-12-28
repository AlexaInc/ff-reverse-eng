package P0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final P0.M.a f3210a = new P0.M.a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public P0.M a(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            Q0.S l9 = Q0.S.l(context);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(l9, "getInstance(context)");
            return l9;
        }

        public void b(android.content.Context context, androidx.work.a configuration) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "configuration");
            Q0.S.f(context, configuration);
        }

        private a() {
        }
    }

    public static P0.M e(android.content.Context context) {
        return f3210a.a(context);
    }

    public static void f(android.content.Context context, androidx.work.a aVar) {
        f3210a.b(context, aVar);
    }

    public final P0.y a(P0.N request) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        return b(kotlin.collections.CollectionsKt.e(request));
    }

    public abstract P0.y b(java.util.List list);

    public P0.y c(java.lang.String uniqueWorkName, P0.EnumC0570i existingWorkPolicy, P0.x request) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        return d(uniqueWorkName, existingWorkPolicy, kotlin.collections.CollectionsKt.e(request));
    }

    public abstract P0.y d(java.lang.String str, P0.EnumC0570i enumC0570i, java.util.List list);
}
