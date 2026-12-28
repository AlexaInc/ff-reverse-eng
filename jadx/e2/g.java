package e2;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import e2.j;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public static final a f18432d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final Map f18433e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f18434a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f18435b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f18436c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int hashCode = activity.hashCode();
            Map map = g.f18433e;
            Integer valueOf = Integer.valueOf(hashCode);
            Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new g(activity, null);
                map.put(valueOf, obj);
            }
            ((g) obj).g();
        }

        public final void b(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            g gVar = (g) g.f18433e.remove(Integer.valueOf(activity.hashCode()));
            if (gVar != null) {
                gVar.h();
            }
        }

        private a() {
        }
    }

    public /* synthetic */ g(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    private final void e() {
        Runnable runnable = new Runnable() { // from class: e2.f
            @Override // java.lang.Runnable
            public final void run() {
                g.f(g.this);
            }
        };
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            this.f18435b.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        try {
            View e5 = a2.g.e((Activity) gVar.f18434a.get());
            Activity activity = (Activity) gVar.f18434a.get();
            if (e5 != null && activity != null) {
                for (View view : c.a(e5)) {
                    if (!W1.d.g(view)) {
                        String d5 = c.d(view);
                        if (d5.length() > 0 && d5.length() <= 300) {
                            j.a aVar = j.f18443e;
                            String localClassName = activity.getLocalClassName();
                            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                            aVar.d(view, e5, localClassName);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        View e5;
        if (this.f18436c.getAndSet(true) || (e5 = a2.g.e((Activity) this.f18434a.get())) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = e5.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        View e5;
        if (this.f18436c.getAndSet(false) && (e5 = a2.g.e((Activity) this.f18434a.get())) != null) {
            ViewTreeObserver viewTreeObserver = e5.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        e();
    }

    private g(Activity activity) {
        this.f18434a = new WeakReference(activity);
        this.f18435b = new Handler(Looper.getMainLooper());
        this.f18436c = new AtomicBoolean(false);
    }
}
