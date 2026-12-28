package i1;

@kotlin.Metadata
/* renamed from: i1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C2098a<T> {

    /* renamed from: b, reason: collision with root package name */
    public static final i1.C2098a.C0329a f24812b = new i1.C2098a.C0329a(null);

    /* renamed from: a, reason: collision with root package name */
    private final j$.util.concurrent.ConcurrentHashMap f24813a = new j$.util.concurrent.ConcurrentHashMap();

    @kotlin.Metadata
    /* renamed from: i1.a$a, reason: collision with other inner class name */
    public static final class C0329a {
        public /* synthetic */ C0329a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0329a() {
        }
    }

    private final java.lang.String b(android.os.Bundle bundle) {
        return bundle.getString("EXTRA_CALLBACK_KEY");
    }

    public final java.lang.Object a(android.os.Bundle bundle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.f24813a.get(b(bundle));
    }

    public final void c(android.app.Activity activity, android.os.Bundle bundle, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
        java.lang.String a9 = G7.D.b(activity.getClass()).a();
        if (a9 == null) {
            a9 = "";
        }
        java.lang.String str = a9 + ":" + activity.hashCode();
        this.f24813a.put(str, obj);
        bundle.putString("EXTRA_CALLBACK_KEY", str);
    }

    public final void d(android.os.Bundle bundle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
        kotlin.jvm.internal.a.b(this.f24813a).remove(b(bundle));
    }
}
