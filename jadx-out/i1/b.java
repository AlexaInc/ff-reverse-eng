package i1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final i1.b.a f24814b = new i1.b.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final android.app.Activity f24815a;

    @kotlin.Metadata
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(android.app.Activity activity, android.content.Intent intent, i.InterfaceC2094a callback) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            i1.c.f24816c.e(activity, intent, callback);
            return com.beetalk.sdk.exts.e.c(activity, intent);
        }

        private a() {
        }
    }

    public b(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        this.f24815a = activity;
    }

    public final void a(androidx.activity.result.ActivityResult result) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
        i1.c.f24816c.f(this.f24815a, result);
        this.f24815a.finish();
    }
}
