package y0;

/* renamed from: y0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3468c {

    /* renamed from: a, reason: collision with root package name */
    public static final y0.C3468c f32862a = new y0.C3468c();

    private C3468c() {
    }

    public final java.lang.Object a(android.content.Context context, java.lang.String tag, kotlin.jvm.functions.Function1 manager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            return manager.invoke(context);
        } catch (java.lang.NoClassDefFoundError unused) {
            android.util.Log.d(tag, "Unable to find adservices code, check manifest for uses-library tag, versionS=" + y0.C3467b.f32859a.b());
            return null;
        }
    }
}
