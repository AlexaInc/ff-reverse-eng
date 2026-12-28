package g;

import F0.d;
import W.C0397x;
import W.InterfaceC0395w;
import W.InterfaceC0400z;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.app.AbstractC0471b;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.C0523t;
import androidx.lifecycle.G;
import androidx.lifecycle.InterfaceC0513i;
import androidx.lifecycle.InterfaceC0519o;
import androidx.lifecycle.M;
import androidx.lifecycle.P;
import androidx.lifecycle.X;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import com.FF.voiceengine.FFVoiceConst;
import g.AbstractActivityC1498j;
import h.C1517a;
import h.InterfaceC1518b;
import i.AbstractC1590c;
import i.InterfaceC1588a;
import j.AbstractC1600a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t0.AbstractC2364a;
import t0.C2365b;

/* renamed from: g.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractActivityC1498j extends androidx.core.app.g implements F0.f, InterfaceC0395w, androidx.core.app.v, androidx.core.app.w, androidx.core.content.e, androidx.core.content.f, b0, InterfaceC0513i, androidx.lifecycle.r, InterfaceC1485A, u, i.d {

    /* renamed from: Y0, reason: collision with root package name */
    private static final c f18752Y0 = new c(null);

    /* renamed from: W0, reason: collision with root package name */
    private final s7.i f18753W0;

    /* renamed from: X, reason: collision with root package name */
    private final CopyOnWriteArrayList f18754X;

    /* renamed from: X0, reason: collision with root package name */
    private final s7.i f18755X0;

    /* renamed from: Y, reason: collision with root package name */
    private boolean f18756Y;

    /* renamed from: Z, reason: collision with root package name */
    private boolean f18757Z;

    /* renamed from: c, reason: collision with root package name */
    private final C1517a f18758c = new C1517a();

    /* renamed from: d, reason: collision with root package name */
    private final C0397x f18759d = new C0397x(new Runnable() { // from class: g.d
        @Override // java.lang.Runnable
        public final void run() {
            AbstractActivityC1498j.W(AbstractActivityC1498j.this);
        }
    });

    /* renamed from: e, reason: collision with root package name */
    private final F0.e f18760e;

    /* renamed from: f, reason: collision with root package name */
    private a0 f18761f;

    /* renamed from: g, reason: collision with root package name */
    private final e f18762g;

    /* renamed from: h, reason: collision with root package name */
    private final s7.i f18763h;

    /* renamed from: i, reason: collision with root package name */
    private int f18764i;

    /* renamed from: j, reason: collision with root package name */
    private final AtomicInteger f18765j;

    /* renamed from: k, reason: collision with root package name */
    private final AbstractC1590c f18766k;

    /* renamed from: l, reason: collision with root package name */
    private final CopyOnWriteArrayList f18767l;

    /* renamed from: v, reason: collision with root package name */
    private final CopyOnWriteArrayList f18768v;

    /* renamed from: w, reason: collision with root package name */
    private final CopyOnWriteArrayList f18769w;

    /* renamed from: x, reason: collision with root package name */
    private final CopyOnWriteArrayList f18770x;

    /* renamed from: y, reason: collision with root package name */
    private final CopyOnWriteArrayList f18771y;

    /* renamed from: g.j$a */
    public static final class a implements InterfaceC0519o {
        a() {
        }

        @Override // androidx.lifecycle.InterfaceC0519o
        public void d(androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
            Intrinsics.checkNotNullParameter(rVar, "source");
            Intrinsics.checkNotNullParameter(aVar, "event");
            AbstractActivityC1498j.this.S();
            AbstractActivityC1498j.this.getLifecycle().d(this);
        }
    }

    /* renamed from: g.j$b */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f18773a = new b();

        private b() {
        }

        @NotNull
        public final OnBackInvokedDispatcher a(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            return onBackInvokedDispatcher;
        }
    }

    /* renamed from: g.j$c */
    private static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* renamed from: g.j$d */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private Object f18774a;

        /* renamed from: b, reason: collision with root package name */
        private a0 f18775b;

        public final a0 a() {
            return this.f18775b;
        }

        public final void b(Object obj) {
            this.f18774a = obj;
        }

        public final void c(a0 a0Var) {
            this.f18775b = a0Var;
        }
    }

    /* renamed from: g.j$e */
    private interface e extends Executor {
        void d();

        void m(View view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g.j$f */
    final class f implements ViewTreeObserver.OnDrawListener, e, Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final long f18776a = SystemClock.uptimeMillis() + FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER;

        /* renamed from: b, reason: collision with root package name */
        private Runnable f18777b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f18778c;

        public f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "this$0");
            Runnable runnable = fVar.f18777b;
            if (runnable != null) {
                Intrinsics.c(runnable);
                runnable.run();
                fVar.f18777b = null;
            }
        }

        @Override // g.AbstractActivityC1498j.e
        public void d() {
            AbstractActivityC1498j.this.getWindow().getDecorView().removeCallbacks(this);
            AbstractActivityC1498j.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f18777b = runnable;
            View decorView = AbstractActivityC1498j.this.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            if (!this.f18778c) {
                decorView.postOnAnimation(new Runnable() { // from class: g.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractActivityC1498j.f.b(AbstractActivityC1498j.f.this);
                    }
                });
            } else if (Intrinsics.a(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // g.AbstractActivityC1498j.e
        public void m(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (this.f18778c) {
                return;
            }
            this.f18778c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f18777b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f18776a) {
                    this.f18778c = false;
                    AbstractActivityC1498j.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f18777b = null;
            if (AbstractActivityC1498j.this.T().c()) {
                this.f18778c = false;
                AbstractActivityC1498j.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractActivityC1498j.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* renamed from: g.j$g */
    public static final class g extends AbstractC1590c {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void s(g gVar, int i5, AbstractC1600a.C0225a c0225a) {
            Intrinsics.checkNotNullParameter(gVar, "this$0");
            gVar.f(i5, c0225a.a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void t(g gVar, int i5, IntentSender.SendIntentException sendIntentException) {
            Intrinsics.checkNotNullParameter(gVar, "this$0");
            Intrinsics.checkNotNullParameter(sendIntentException, "$e");
            gVar.e(i5, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
        }

        @Override // i.AbstractC1590c
        public void i(final int i5, AbstractC1600a abstractC1600a, Object obj, androidx.core.app.c cVar) {
            Bundle b5;
            final int i6;
            Intrinsics.checkNotNullParameter(abstractC1600a, "contract");
            AbstractActivityC1498j abstractActivityC1498j = AbstractActivityC1498j.this;
            final AbstractC1600a.C0225a b6 = abstractC1600a.b(abstractActivityC1498j, obj);
            if (b6 != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: g.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractActivityC1498j.g.s(AbstractActivityC1498j.g.this, i5, b6);
                    }
                });
                return;
            }
            Intent a5 = abstractC1600a.a(abstractActivityC1498j, obj);
            if (a5.getExtras() != null) {
                Bundle extras = a5.getExtras();
                Intrinsics.c(extras);
                if (extras.getClassLoader() == null) {
                    a5.setExtrasClassLoader(abstractActivityC1498j.getClassLoader());
                }
            }
            if (a5.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                b5 = a5.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                a5.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                b5 = cVar != null ? cVar.b() : null;
            }
            Bundle bundle = b5;
            if (Intrinsics.a("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", a5.getAction())) {
                String[] stringArrayExtra = a5.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                AbstractC0471b.v(abstractActivityC1498j, stringArrayExtra, i5);
                return;
            }
            if (!Intrinsics.a("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", a5.getAction())) {
                AbstractC0471b.x(abstractActivityC1498j, a5, i5, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) a5.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                Intrinsics.c(intentSenderRequest);
                i6 = i5;
            } catch (IntentSender.SendIntentException e5) {
                e = e5;
                i6 = i5;
            }
            try {
                AbstractC0471b.y(abstractActivityC1498j, intentSenderRequest.n(), i6, intentSenderRequest.i(), intentSenderRequest.l(), intentSenderRequest.m(), 0, bundle);
            } catch (IntentSender.SendIntentException e6) {
                e = e6;
                final IntentSender.SendIntentException sendIntentException = e;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: g.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractActivityC1498j.g.t(AbstractActivityC1498j.g.this, i6, sendIntentException);
                    }
                });
            }
        }
    }

    /* renamed from: g.j$h */
    static final class h extends G7.n implements Function0 {
        h() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final P invoke() {
            Application application = AbstractActivityC1498j.this.getApplication();
            AbstractActivityC1498j abstractActivityC1498j = AbstractActivityC1498j.this;
            return new P(application, abstractActivityC1498j, abstractActivityC1498j.getIntent() != null ? AbstractActivityC1498j.this.getIntent().getExtras() : null);
        }
    }

    /* renamed from: g.j$i */
    static final class i extends G7.n implements Function0 {

        /* renamed from: g.j$i$a */
        static final class a extends G7.n implements Function0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractActivityC1498j f18783b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(AbstractActivityC1498j abstractActivityC1498j) {
                super(0);
                this.f18783b = abstractActivityC1498j;
            }

            public final void c() {
                this.f18783b.reportFullyDrawn();
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                c();
                return Unit.a;
            }
        }

        i() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final t invoke() {
            return new t(AbstractActivityC1498j.this.f18762g, new a(AbstractActivityC1498j.this));
        }
    }

    /* renamed from: g.j$j, reason: collision with other inner class name */
    static final class C0214j extends G7.n implements Function0 {
        C0214j() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(AbstractActivityC1498j abstractActivityC1498j) {
            Intrinsics.checkNotNullParameter(abstractActivityC1498j, "this$0");
            try {
                AbstractActivityC1498j.super.onBackPressed();
            } catch (IllegalStateException e5) {
                if (!Intrinsics.a(e5.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e5;
                }
            } catch (NullPointerException e6) {
                if (!Intrinsics.a(e6.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e6;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(AbstractActivityC1498j abstractActivityC1498j, y yVar) {
            Intrinsics.checkNotNullParameter(abstractActivityC1498j, "this$0");
            Intrinsics.checkNotNullParameter(yVar, "$dispatcher");
            abstractActivityC1498j.N(yVar);
        }

        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public final y invoke() {
            final AbstractActivityC1498j abstractActivityC1498j = AbstractActivityC1498j.this;
            final y yVar = new y(new Runnable() { // from class: g.n
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractActivityC1498j.C0214j.g(AbstractActivityC1498j.this);
                }
            });
            final AbstractActivityC1498j abstractActivityC1498j2 = AbstractActivityC1498j.this;
            if (Build.VERSION.SDK_INT >= 33) {
                if (!Intrinsics.a(Looper.myLooper(), Looper.getMainLooper())) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: g.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractActivityC1498j.C0214j.h(AbstractActivityC1498j.this, yVar);
                        }
                    });
                    return yVar;
                }
                abstractActivityC1498j2.N(yVar);
            }
            return yVar;
        }
    }

    public AbstractActivityC1498j() {
        F0.e a5 = F0.e.f504d.a(this);
        this.f18760e = a5;
        this.f18762g = R();
        this.f18763h = s7.j.a(new i());
        this.f18765j = new AtomicInteger();
        this.f18766k = new g();
        this.f18767l = new CopyOnWriteArrayList();
        this.f18768v = new CopyOnWriteArrayList();
        this.f18769w = new CopyOnWriteArrayList();
        this.f18770x = new CopyOnWriteArrayList();
        this.f18771y = new CopyOnWriteArrayList();
        this.f18754X = new CopyOnWriteArrayList();
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().a(new InterfaceC0519o() { // from class: g.e
            @Override // androidx.lifecycle.InterfaceC0519o
            public final void d(androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
                AbstractActivityC1498j.F(AbstractActivityC1498j.this, rVar, aVar);
            }
        });
        getLifecycle().a(new InterfaceC0519o() { // from class: g.f
            @Override // androidx.lifecycle.InterfaceC0519o
            public final void d(androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
                AbstractActivityC1498j.G(AbstractActivityC1498j.this, rVar, aVar);
            }
        });
        getLifecycle().a(new a());
        a5.c();
        M.c(this);
        if (Build.VERSION.SDK_INT <= 23) {
            getLifecycle().a(new v(this));
        }
        r().h("android:support:activity-result", new d.c() { // from class: g.g
            @Override // F0.d.c
            public final Bundle a() {
                Bundle H5;
                H5 = AbstractActivityC1498j.H(AbstractActivityC1498j.this);
                return H5;
            }
        });
        P(new InterfaceC1518b() { // from class: g.h
            @Override // h.InterfaceC1518b
            public final void a(Context context) {
                AbstractActivityC1498j.I(AbstractActivityC1498j.this, context);
            }
        });
        this.f18753W0 = s7.j.a(new h());
        this.f18755X0 = s7.j.a(new C0214j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(AbstractActivityC1498j abstractActivityC1498j, androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
        Window window;
        View peekDecorView;
        Intrinsics.checkNotNullParameter(abstractActivityC1498j, "this$0");
        Intrinsics.checkNotNullParameter(rVar, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar != AbstractC0515k.a.ON_STOP || (window = abstractActivityC1498j.getWindow()) == null || (peekDecorView = window.peekDecorView()) == null) {
            return;
        }
        peekDecorView.cancelPendingInputEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(AbstractActivityC1498j abstractActivityC1498j, androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(abstractActivityC1498j, "this$0");
        Intrinsics.checkNotNullParameter(rVar, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar == AbstractC0515k.a.ON_DESTROY) {
            abstractActivityC1498j.f18758c.b();
            if (!abstractActivityC1498j.isChangingConfigurations()) {
                abstractActivityC1498j.m().a();
            }
            abstractActivityC1498j.f18762g.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle H(AbstractActivityC1498j abstractActivityC1498j) {
        Intrinsics.checkNotNullParameter(abstractActivityC1498j, "this$0");
        Bundle bundle = new Bundle();
        abstractActivityC1498j.f18766k.k(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(AbstractActivityC1498j abstractActivityC1498j, Context context) {
        Intrinsics.checkNotNullParameter(abstractActivityC1498j, "this$0");
        Intrinsics.checkNotNullParameter(context, "it");
        Bundle b5 = abstractActivityC1498j.r().b("android:support:activity-result");
        if (b5 != null) {
            abstractActivityC1498j.f18766k.j(b5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(final y yVar) {
        getLifecycle().a(new InterfaceC0519o() { // from class: g.i
            @Override // androidx.lifecycle.InterfaceC0519o
            public final void d(androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
                AbstractActivityC1498j.O(y.this, this, rVar, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(y yVar, AbstractActivityC1498j abstractActivityC1498j, androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(yVar, "$dispatcher");
        Intrinsics.checkNotNullParameter(abstractActivityC1498j, "this$0");
        Intrinsics.checkNotNullParameter(rVar, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar == AbstractC0515k.a.ON_CREATE) {
            yVar.n(b.f18773a.a(abstractActivityC1498j));
        }
    }

    private final e R() {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S() {
        if (this.f18761f == null) {
            d dVar = (d) getLastNonConfigurationInstance();
            if (dVar != null) {
                this.f18761f = dVar.a();
            }
            if (this.f18761f == null) {
                this.f18761f = new a0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(AbstractActivityC1498j abstractActivityC1498j) {
        Intrinsics.checkNotNullParameter(abstractActivityC1498j, "this$0");
        abstractActivityC1498j.V();
    }

    public final void P(InterfaceC1518b interfaceC1518b) {
        Intrinsics.checkNotNullParameter(interfaceC1518b, "listener");
        this.f18758c.a(interfaceC1518b);
    }

    public final void Q(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18769w.add(aVar);
    }

    public t T() {
        return (t) this.f18763h.getValue();
    }

    public void U() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        c0.a(decorView, this);
        View decorView2 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
        d0.a(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "window.decorView");
        F0.g.a(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView4, "window.decorView");
        AbstractC1488D.a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView5, "window.decorView");
        AbstractC1487C.a(decorView5, this);
    }

    public void V() {
        invalidateOptionsMenu();
    }

    public Object X() {
        return null;
    }

    public final ActivityResultLauncher Y(AbstractC1600a abstractC1600a, InterfaceC1588a interfaceC1588a) {
        Intrinsics.checkNotNullParameter(abstractC1600a, "contract");
        Intrinsics.checkNotNullParameter(interfaceC1588a, "callback");
        return Z(abstractC1600a, this.f18766k, interfaceC1588a);
    }

    public final ActivityResultLauncher Z(AbstractC1600a abstractC1600a, AbstractC1590c abstractC1590c, InterfaceC1588a interfaceC1588a) {
        Intrinsics.checkNotNullParameter(abstractC1600a, "contract");
        Intrinsics.checkNotNullParameter(abstractC1590c, "registry");
        Intrinsics.checkNotNullParameter(interfaceC1588a, "callback");
        return abstractC1590c.l("activity_rq#" + this.f18765j.getAndIncrement(), this, abstractC1600a, interfaceC1588a);
    }

    public final void a0(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18769w.remove(aVar);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        U();
        e eVar = this.f18762g;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        eVar.m(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // g.InterfaceC1485A
    public final y b() {
        return (y) this.f18755X0.getValue();
    }

    @Override // androidx.core.app.v
    public final void d(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18770x.remove(aVar);
    }

    @Override // androidx.lifecycle.InterfaceC0513i
    public X.c f() {
        return (X.c) this.f18753W0.getValue();
    }

    @Override // androidx.lifecycle.InterfaceC0513i
    public AbstractC2364a g() {
        C2365b c2365b = new C2365b(null, 1, null);
        if (getApplication() != null) {
            AbstractC2364a.b bVar = X.a.f7314g;
            Application application = getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "application");
            c2365b.c(bVar, application);
        }
        c2365b.c(M.f7282a, this);
        c2365b.c(M.f7283b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            c2365b.c(M.f7284c, extras);
        }
        return c2365b;
    }

    @Override // androidx.core.app.g, androidx.lifecycle.r
    public AbstractC0515k getLifecycle() {
        return super.getLifecycle();
    }

    @Override // i.d
    public final AbstractC1590c h() {
        return this.f18766k;
    }

    @Override // androidx.core.app.v
    public final void i(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18770x.add(aVar);
    }

    @Override // androidx.core.content.e
    public final void k(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18767l.add(aVar);
    }

    @Override // W.InterfaceC0395w
    public void l(InterfaceC0400z interfaceC0400z) {
        Intrinsics.checkNotNullParameter(interfaceC0400z, "provider");
        this.f18759d.a(interfaceC0400z);
    }

    @Override // androidx.lifecycle.b0
    public a0 m() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        S();
        a0 a0Var = this.f18761f;
        Intrinsics.c(a0Var);
        return a0Var;
    }

    @Override // androidx.core.content.f
    public final void n(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18768v.remove(aVar);
    }

    @Override // androidx.core.content.f
    public final void o(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18768v.add(aVar);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i5, int i6, Intent intent) {
        if (this.f18766k.e(i5, i6, intent)) {
            return;
        }
        super.onActivityResult(i5, i6, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        b().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f18767l.iterator();
        while (it.hasNext()) {
            ((V.a) it.next()).accept(configuration);
        }
    }

    @Override // androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f18760e.d(bundle);
        this.f18758c.c(this);
        super.onCreate(bundle);
        G.f7268b.c(this);
        int i5 = this.f18764i;
        if (i5 != 0) {
            setContentView(i5);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i5, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (i5 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i5, menu);
        this.f18759d.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i5, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "item");
        if (super.onMenuItemSelected(i5, menuItem)) {
            return true;
        }
        if (i5 == 0) {
            return this.f18759d.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z5) {
        if (this.f18756Y) {
            return;
        }
        Iterator it = this.f18770x.iterator();
        while (it.hasNext()) {
            ((V.a) it.next()).accept(new androidx.core.app.n(z5));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f18769w.iterator();
        while (it.hasNext()) {
            ((V.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i5, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.f18759d.c(menu);
        super.onPanelClosed(i5, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z5) {
        if (this.f18757Z) {
            return;
        }
        Iterator it = this.f18771y.iterator();
        while (it.hasNext()) {
            ((V.a) it.next()).accept(new androidx.core.app.y(z5));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i5, View view, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (i5 != 0) {
            return true;
        }
        super.onPreparePanel(i5, view, menu);
        this.f18759d.e(menu);
        return true;
    }

    @Override // android.app.Activity, androidx.core.app.AbstractC0471b.e
    public void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        if (this.f18766k.e(i5, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i5, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        d dVar;
        Object X5 = X();
        a0 a0Var = this.f18761f;
        if (a0Var == null && (dVar = (d) getLastNonConfigurationInstance()) != null) {
            a0Var = dVar.a();
        }
        if (a0Var == null && X5 == null) {
            return null;
        }
        d dVar2 = new d();
        dVar2.b(X5);
        dVar2.c(a0Var);
        return dVar2;
    }

    @Override // androidx.core.app.g, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        if (getLifecycle() instanceof C0523t) {
            AbstractC0515k lifecycle = getLifecycle();
            Intrinsics.d(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((C0523t) lifecycle).n(AbstractC0515k.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f18760e.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i5) {
        super.onTrimMemory(i5);
        Iterator it = this.f18768v.iterator();
        while (it.hasNext()) {
            ((V.a) it.next()).accept(Integer.valueOf(i5));
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f18754X.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // androidx.core.app.w
    public final void q(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18771y.add(aVar);
    }

    @Override // F0.f
    public final F0.d r() {
        return this.f18760e.b();
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (K0.a.h()) {
                K0.a.c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            T().b();
            K0.a.f();
        } catch (Throwable th) {
            K0.a.f();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i5) {
        U();
        e eVar = this.f18762g;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        eVar.m(decorView);
        super.setContentView(i5);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i5) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, i5);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i5, Intent intent, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8);
    }

    @Override // androidx.core.content.e
    public final void u(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18767l.remove(aVar);
    }

    @Override // androidx.core.app.w
    public final void v(V.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f18771y.remove(aVar);
    }

    @Override // W.InterfaceC0395w
    public void w(InterfaceC0400z interfaceC0400z) {
        Intrinsics.checkNotNullParameter(interfaceC0400z, "provider");
        this.f18759d.f(interfaceC0400z);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i5, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, i5, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i5, Intent intent, int i6, int i7, int i8, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z5, Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        this.f18756Y = true;
        try {
            super.onMultiWindowModeChanged(z5, configuration);
            this.f18756Y = false;
            Iterator it = this.f18770x.iterator();
            while (it.hasNext()) {
                ((V.a) it.next()).accept(new androidx.core.app.n(z5, configuration));
            }
        } catch (Throwable th) {
            this.f18756Y = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z5, Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        this.f18757Z = true;
        try {
            super.onPictureInPictureModeChanged(z5, configuration);
            this.f18757Z = false;
            Iterator it = this.f18771y.iterator();
            while (it.hasNext()) {
                ((V.a) it.next()).accept(new androidx.core.app.y(z5, configuration));
            }
        } catch (Throwable th) {
            this.f18757Z = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        U();
        e eVar = this.f18762g;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        eVar.m(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        U();
        e eVar = this.f18762g;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        eVar.m(decorView);
        super.setContentView(view, layoutParams);
    }
}
