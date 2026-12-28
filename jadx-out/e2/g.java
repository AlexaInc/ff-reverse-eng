package e2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public static final e2.g.a f23477d = new e2.g.a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.Map f23478e = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.ref.WeakReference f23479a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f23480b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f23481c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            int hashCode = activity.hashCode();
            java.util.Map map = e2.g.f23478e;
            java.lang.Integer valueOf = java.lang.Integer.valueOf(hashCode);
            java.lang.Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new e2.g(activity, null);
                map.put(valueOf, obj);
            }
            ((e2.g) obj).g();
        }

        public final void b(android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            e2.g gVar = (e2.g) e2.g.f23478e.remove(java.lang.Integer.valueOf(activity.hashCode()));
            if (gVar != null) {
                gVar.h();
            }
        }

        private a() {
        }
    }

    public /* synthetic */ g(android.app.Activity activity, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    private final void e() {
        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: e2.f
            @Override // java.lang.Runnable
            public final void run() {
                e2.g.f(e2.g.this);
            }
        };
        if (java.lang.Thread.currentThread() == android.os.Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            this.f23480b.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(e2.g this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            android.view.View e9 = a2.g.e((android.app.Activity) this$0.f23479a.get());
            android.app.Activity activity = (android.app.Activity) this$0.f23479a.get();
            if (e9 != null && activity != null) {
                for (android.view.View view : e2.c.a(e9)) {
                    if (!W1.d.g(view)) {
                        java.lang.String d9 = e2.c.d(view);
                        if (d9.length() > 0 && d9.length() <= 300) {
                            e2.j.a aVar = e2.j.f23488e;
                            java.lang.String localClassName = activity.getLocalClassName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                            aVar.d(view, e9, localClassName);
                        }
                    }
                }
            }
        } catch (java.lang.Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        android.view.View e9;
        if (this.f23481c.getAndSet(true) || (e9 = a2.g.e((android.app.Activity) this.f23479a.get())) == null) {
            return;
        }
        android.view.ViewTreeObserver viewTreeObserver = e9.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        android.view.View e9;
        if (this.f23481c.getAndSet(false) && (e9 = a2.g.e((android.app.Activity) this.f23479a.get())) != null) {
            android.view.ViewTreeObserver viewTreeObserver = e9.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        e();
    }

    private g(android.app.Activity activity) {
        this.f23479a = new java.lang.ref.WeakReference(activity);
        this.f23480b = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f23481c = new java.util.concurrent.atomic.AtomicBoolean(false);
    }
}
