package C0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: m, reason: collision with root package name */
    public static final a f169m = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public G0.h f170a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f171b;

    /* renamed from: c, reason: collision with root package name */
    private Runnable f172c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f173d;

    /* renamed from: e, reason: collision with root package name */
    private long f174e;

    /* renamed from: f, reason: collision with root package name */
    private final Executor f175f;

    /* renamed from: g, reason: collision with root package name */
    private int f176g;

    /* renamed from: h, reason: collision with root package name */
    private long f177h;

    /* renamed from: i, reason: collision with root package name */
    private G0.g f178i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f179j;

    /* renamed from: k, reason: collision with root package name */
    private final Runnable f180k;

    /* renamed from: l, reason: collision with root package name */
    private final Runnable f181l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(long j5, TimeUnit timeUnit, Executor executor) {
        Intrinsics.checkNotNullParameter(timeUnit, "autoCloseTimeUnit");
        Intrinsics.checkNotNullParameter(executor, "autoCloseExecutor");
        this.f171b = new Handler(Looper.getMainLooper());
        this.f173d = new Object();
        this.f174e = timeUnit.toMillis(j5);
        this.f175f = executor;
        this.f177h = SystemClock.uptimeMillis();
        this.f180k = new Runnable() { // from class: C0.a
            @Override // java.lang.Runnable
            public final void run() {
                c.f(c.this);
            }
        };
        this.f181l = new Runnable() { // from class: C0.b
            @Override // java.lang.Runnable
            public final void run() {
                c.c(c.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(c cVar) {
        Unit unit;
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        synchronized (cVar.f173d) {
            try {
                if (SystemClock.uptimeMillis() - cVar.f177h < cVar.f174e) {
                    return;
                }
                if (cVar.f176g != 0) {
                    return;
                }
                Runnable runnable = cVar.f172c;
                if (runnable != null) {
                    runnable.run();
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                G0.g gVar = cVar.f178i;
                if (gVar != null && gVar.isOpen()) {
                    gVar.close();
                }
                cVar.f178i = null;
                Unit unit2 = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        cVar.f175f.execute(cVar.f181l);
    }

    public final void d() {
        synchronized (this.f173d) {
            try {
                this.f179j = true;
                G0.g gVar = this.f178i;
                if (gVar != null) {
                    gVar.close();
                }
                this.f178i = null;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.f173d) {
            try {
                int i5 = this.f176g;
                if (i5 <= 0) {
                    throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i6 = i5 - 1;
                this.f176g = i6;
                if (i6 == 0) {
                    if (this.f178i == null) {
                        return;
                    } else {
                        this.f171b.postDelayed(this.f180k, this.f174e);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object g(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        try {
            return function1.invoke(j());
        } finally {
            e();
        }
    }

    public final G0.g h() {
        return this.f178i;
    }

    public final G0.h i() {
        G0.h hVar = this.f170a;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.q("delegateOpenHelper");
        return null;
    }

    public final G0.g j() {
        synchronized (this.f173d) {
            this.f171b.removeCallbacks(this.f180k);
            this.f176g++;
            if (this.f179j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            G0.g gVar = this.f178i;
            if (gVar != null && gVar.isOpen()) {
                return gVar;
            }
            G0.g R02 = i().R0();
            this.f178i = R02;
            return R02;
        }
    }

    public final void k(G0.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "delegateOpenHelper");
        m(hVar);
    }

    public final void l(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "onAutoClose");
        this.f172c = runnable;
    }

    public final void m(G0.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.f170a = hVar;
    }
}
