package i1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class c extends i1.C2098a<i.InterfaceC2094a> {

    /* renamed from: c, reason: collision with root package name */
    public static final i1.c f24816c = new i1.c();

    private c() {
    }

    public final void e(android.app.Activity activity, android.content.Intent intent, i.InterfaceC2094a callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        android.os.Bundle bundle = new android.os.Bundle();
        intent.putExtra("EXTRA_BUNDLE_KEY", bundle);
        c(activity, bundle, callback);
    }

    public final void f(android.app.Activity activity, androidx.activity.result.ActivityResult result) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
        android.os.Bundle bundleExtra = activity.getIntent().getBundleExtra("EXTRA_BUNDLE_KEY");
        if (bundleExtra == null) {
            return;
        }
        i.InterfaceC2094a interfaceC2094a = (i.InterfaceC2094a) a(bundleExtra);
        d(bundleExtra);
        if (interfaceC2094a != null) {
            interfaceC2094a.a(result);
        }
    }
}
