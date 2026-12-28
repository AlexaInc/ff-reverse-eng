package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class E implements androidx.lifecycle.r {

    /* renamed from: i, reason: collision with root package name */
    public static final androidx.lifecycle.E.b f10220i = new androidx.lifecycle.E.b(null);

    /* renamed from: j, reason: collision with root package name */
    private static final androidx.lifecycle.E f10221j = new androidx.lifecycle.E();

    /* renamed from: a, reason: collision with root package name */
    private int f10222a;

    /* renamed from: b, reason: collision with root package name */
    private int f10223b;

    /* renamed from: e, reason: collision with root package name */
    private android.os.Handler f10226e;

    /* renamed from: c, reason: collision with root package name */
    private boolean f10224c = true;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10225d = true;

    /* renamed from: f, reason: collision with root package name */
    private final androidx.lifecycle.C0861t f10227f = new androidx.lifecycle.C0861t(this);

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.Runnable f10228g = new java.lang.Runnable() { // from class: androidx.lifecycle.D
        @Override // java.lang.Runnable
        public final void run() {
            androidx.lifecycle.E.j(androidx.lifecycle.E.this);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final androidx.lifecycle.G.a f10229h = new androidx.lifecycle.E.d();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final androidx.lifecycle.E.a f10230a = new androidx.lifecycle.E.a();

        private a() {
        }

        public static final void a(@org.jetbrains.annotations.NotNull android.app.Activity activity, @org.jetbrains.annotations.NotNull android.app.Application.ActivityLifecycleCallbacks callback) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.lifecycle.r a() {
            return androidx.lifecycle.E.f10221j;
        }

        public final void b(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            androidx.lifecycle.E.f10221j.i(context);
        }

        private b() {
        }
    }

    public static final class c extends androidx.lifecycle.AbstractC0849g {

        public static final class a extends androidx.lifecycle.AbstractC0849g {
            final /* synthetic */ androidx.lifecycle.E this$0;

            a(androidx.lifecycle.E e9) {
                this.this$0 = e9;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.f();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.g();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.AbstractC0849g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@org.jetbrains.annotations.NotNull android.app.Activity activity, android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            if (android.os.Build.VERSION.SDK_INT < 29) {
                androidx.lifecycle.G.f10234b.b(activity).e(androidx.lifecycle.E.this.f10229h);
            }
        }

        @Override // androidx.lifecycle.AbstractC0849g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.E.this.e();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@org.jetbrains.annotations.NotNull android.app.Activity activity, android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.E.a.a(activity, new androidx.lifecycle.E.c.a(androidx.lifecycle.E.this));
        }

        @Override // androidx.lifecycle.AbstractC0849g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            androidx.lifecycle.E.this.h();
        }
    }

    public static final class d implements androidx.lifecycle.G.a {
        d() {
        }

        @Override // androidx.lifecycle.G.a
        public void a() {
            androidx.lifecycle.E.this.f();
        }

        @Override // androidx.lifecycle.G.a
        public void b() {
            androidx.lifecycle.E.this.g();
        }

        @Override // androidx.lifecycle.G.a
        public void onCreate() {
        }
    }

    private E() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(androidx.lifecycle.E this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.k();
        this$0.l();
    }

    public final void e() {
        int i9 = this.f10223b - 1;
        this.f10223b = i9;
        if (i9 == 0) {
            android.os.Handler handler = this.f10226e;
            kotlin.jvm.internal.Intrinsics.c(handler);
            handler.postDelayed(this.f10228g, 700L);
        }
    }

    public final void f() {
        int i9 = this.f10223b + 1;
        this.f10223b = i9;
        if (i9 == 1) {
            if (this.f10224c) {
                this.f10227f.i(androidx.lifecycle.AbstractC0853k.a.ON_RESUME);
                this.f10224c = false;
            } else {
                android.os.Handler handler = this.f10226e;
                kotlin.jvm.internal.Intrinsics.c(handler);
                handler.removeCallbacks(this.f10228g);
            }
        }
    }

    public final void g() {
        int i9 = this.f10222a + 1;
        this.f10222a = i9;
        if (i9 == 1 && this.f10225d) {
            this.f10227f.i(androidx.lifecycle.AbstractC0853k.a.ON_START);
            this.f10225d = false;
        }
    }

    @Override // androidx.lifecycle.r
    public androidx.lifecycle.AbstractC0853k getLifecycle() {
        return this.f10227f;
    }

    public final void h() {
        this.f10222a--;
        l();
    }

    public final void i(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.f10226e = new android.os.Handler();
        this.f10227f.i(androidx.lifecycle.AbstractC0853k.a.ON_CREATE);
        android.content.Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((android.app.Application) applicationContext).registerActivityLifecycleCallbacks(new androidx.lifecycle.E.c());
    }

    public final void k() {
        if (this.f10223b == 0) {
            this.f10224c = true;
            this.f10227f.i(androidx.lifecycle.AbstractC0853k.a.ON_PAUSE);
        }
    }

    public final void l() {
        if (this.f10222a == 0 && this.f10224c) {
            this.f10227f.i(androidx.lifecycle.AbstractC0853k.a.ON_STOP);
            this.f10225d = true;
        }
    }
}
