package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public class G extends android.app.Fragment {

    /* renamed from: b, reason: collision with root package name */
    public static final androidx.lifecycle.G.b f10234b = new androidx.lifecycle.G.b(null);

    /* renamed from: a, reason: collision with root package name */
    private androidx.lifecycle.G.a f10235a;

    public interface a {
        void a();

        void b();

        void onCreate();
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(android.app.Activity activity, androidx.lifecycle.AbstractC0853k.a event) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
            if (activity instanceof androidx.lifecycle.r) {
                androidx.lifecycle.AbstractC0853k lifecycle = ((androidx.lifecycle.r) activity).getLifecycle();
                if (lifecycle instanceof androidx.lifecycle.C0861t) {
                    ((androidx.lifecycle.C0861t) lifecycle).i(event);
                }
            }
        }

        public final androidx.lifecycle.G b(android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "<this>");
            android.app.Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            kotlin.jvm.internal.Intrinsics.d(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            return (androidx.lifecycle.G) findFragmentByTag;
        }

        public final void c(android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                androidx.lifecycle.G.c.Companion.a(activity);
            }
            android.app.FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
                fragmentManager.beginTransaction().add(new androidx.lifecycle.G(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
                fragmentManager.executePendingTransactions();
            }
        }

        private b() {
        }
    }

    public static final class c implements android.app.Application.ActivityLifecycleCallbacks {

        @org.jetbrains.annotations.NotNull
        public static final androidx.lifecycle.G.c.a Companion = new androidx.lifecycle.G.c.a(null);

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final void a(android.app.Activity activity) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
                activity.registerActivityLifecycleCallbacks(new androidx.lifecycle.G.c());
            }

            private a() {
            }
        }

        public static final void registerIn(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            Companion.a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@org.jetbrains.annotations.NotNull android.app.Activity activity, android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(@org.jetbrains.annotations.NotNull android.app.Activity activity, android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.G.f10234b.a(activity, androidx.lifecycle.AbstractC0853k.a.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.G.f10234b.a(activity, androidx.lifecycle.AbstractC0853k.a.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.G.f10234b.a(activity, androidx.lifecycle.AbstractC0853k.a.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.G.f10234b.a(activity, androidx.lifecycle.AbstractC0853k.a.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.G.f10234b.a(activity, androidx.lifecycle.AbstractC0853k.a.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.G.f10234b.a(activity, androidx.lifecycle.AbstractC0853k.a.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@org.jetbrains.annotations.NotNull android.app.Activity activity, @org.jetbrains.annotations.NotNull android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        }
    }

    private final void a(androidx.lifecycle.AbstractC0853k.a aVar) {
        if (android.os.Build.VERSION.SDK_INT < 29) {
            androidx.lifecycle.G.b bVar = f10234b;
            android.app.Activity activity = getActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(activity, "activity");
            bVar.a(activity, aVar);
        }
    }

    private final void b(androidx.lifecycle.G.a aVar) {
        if (aVar != null) {
            aVar.onCreate();
        }
    }

    private final void c(androidx.lifecycle.G.a aVar) {
        if (aVar != null) {
            aVar.a();
        }
    }

    private final void d(androidx.lifecycle.G.a aVar) {
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void e(androidx.lifecycle.G.a aVar) {
        this.f10235a = aVar;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(android.os.Bundle bundle) {
        super.onActivityCreated(bundle);
        b(this.f10235a);
        a(androidx.lifecycle.AbstractC0853k.a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a(androidx.lifecycle.AbstractC0853k.a.ON_DESTROY);
        this.f10235a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        a(androidx.lifecycle.AbstractC0853k.a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        c(this.f10235a);
        a(androidx.lifecycle.AbstractC0853k.a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        d(this.f10235a);
        a(androidx.lifecycle.AbstractC0853k.a.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        a(androidx.lifecycle.AbstractC0853k.a.ON_STOP);
    }
}
