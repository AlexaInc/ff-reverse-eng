package androidx.lifecycle;

/* renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0856n {

    /* renamed from: a, reason: collision with root package name */
    public static final androidx.lifecycle.C0856n f10314a = new androidx.lifecycle.C0856n();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicBoolean f10315b = new java.util.concurrent.atomic.AtomicBoolean(false);

    /* renamed from: androidx.lifecycle.n$a */
    public static final class a extends androidx.lifecycle.AbstractC0849g {
        @Override // androidx.lifecycle.AbstractC0849g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@org.jetbrains.annotations.NotNull android.app.Activity activity, android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.G.f10234b.c(activity);
        }
    }

    private C0856n() {
    }

    public static final void a(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (f10315b.getAndSet(true)) {
            return;
        }
        android.content.Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((android.app.Application) applicationContext).registerActivityLifecycleCallbacks(new androidx.lifecycle.C0856n.a());
    }
}
