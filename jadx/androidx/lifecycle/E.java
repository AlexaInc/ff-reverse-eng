package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.G;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E implements r {

    /* renamed from: i, reason: collision with root package name */
    public static final b f7254i = new b(null);

    /* renamed from: j, reason: collision with root package name */
    private static final E f7255j = new E();

    /* renamed from: a, reason: collision with root package name */
    private int f7256a;

    /* renamed from: b, reason: collision with root package name */
    private int f7257b;

    /* renamed from: e, reason: collision with root package name */
    private Handler f7260e;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7258c = true;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7259d = true;

    /* renamed from: f, reason: collision with root package name */
    private final C0523t f7261f = new C0523t(this);

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f7262g = new Runnable() { // from class: androidx.lifecycle.D
        @Override // java.lang.Runnable
        public final void run() {
            E.j(E.this);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final G.a f7263h = new d();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f7264a = new a();

        private a() {
        }

        public static final void a(@NotNull Activity activity, @NotNull Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a() {
            return E.f7255j;
        }

        public final void b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            E.f7255j.i(context);
        }

        private b() {
        }
    }

    public static final class c extends AbstractC0511g {

        public static final class a extends AbstractC0511g {
            final /* synthetic */ E this$0;

            a(E e5) {
                this.this$0 = e5;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.f();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.g();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.AbstractC0511g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                G.f7268b.b(activity).e(E.this.f7263h);
            }
        }

        @Override // androidx.lifecycle.AbstractC0511g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            E.this.e();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@NotNull Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            a.a(activity, new a(E.this));
        }

        @Override // androidx.lifecycle.AbstractC0511g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            E.this.h();
        }
    }

    public static final class d implements G.a {
        d() {
        }

        @Override // androidx.lifecycle.G.a
        public void a() {
            E.this.f();
        }

        @Override // androidx.lifecycle.G.a
        public void b() {
            E.this.g();
        }

        @Override // androidx.lifecycle.G.a
        public void onCreate() {
        }
    }

    private E() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(E e5) {
        Intrinsics.checkNotNullParameter(e5, "this$0");
        e5.k();
        e5.l();
    }

    public final void e() {
        int i5 = this.f7257b - 1;
        this.f7257b = i5;
        if (i5 == 0) {
            Handler handler = this.f7260e;
            Intrinsics.c(handler);
            handler.postDelayed(this.f7262g, 700L);
        }
    }

    public final void f() {
        int i5 = this.f7257b + 1;
        this.f7257b = i5;
        if (i5 == 1) {
            if (this.f7258c) {
                this.f7261f.i(AbstractC0515k.a.ON_RESUME);
                this.f7258c = false;
            } else {
                Handler handler = this.f7260e;
                Intrinsics.c(handler);
                handler.removeCallbacks(this.f7262g);
            }
        }
    }

    public final void g() {
        int i5 = this.f7256a + 1;
        this.f7256a = i5;
        if (i5 == 1 && this.f7259d) {
            this.f7261f.i(AbstractC0515k.a.ON_START);
            this.f7259d = false;
        }
    }

    @Override // androidx.lifecycle.r
    public AbstractC0515k getLifecycle() {
        return this.f7261f;
    }

    public final void h() {
        this.f7256a--;
        l();
    }

    public final void i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7260e = new Handler();
        this.f7261f.i(AbstractC0515k.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void k() {
        if (this.f7257b == 0) {
            this.f7258c = true;
            this.f7261f.i(AbstractC0515k.a.ON_PAUSE);
        }
    }

    public final void l() {
        if (this.f7256a == 0 && this.f7258c) {
            this.f7261f.i(AbstractC0515k.a.ON_STOP);
            this.f7259d = true;
        }
    }
}
