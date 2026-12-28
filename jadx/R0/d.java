package R0;

import P0.G;
import Q0.C0324y;
import Q0.M;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final G f2196a;

    /* renamed from: b, reason: collision with root package name */
    private final M f2197b;

    /* renamed from: c, reason: collision with root package name */
    private final long f2198c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f2199d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f2200e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(G g5, M m5) {
        this(g5, m5, 0L, 4, null);
        Intrinsics.checkNotNullParameter(g5, "runnableScheduler");
        Intrinsics.checkNotNullParameter(m5, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d dVar, C0324y c0324y) {
        dVar.f2197b.c(c0324y, 3);
    }

    public final void b(C0324y c0324y) {
        Runnable runnable;
        Intrinsics.checkNotNullParameter(c0324y, "token");
        synchronized (this.f2199d) {
            runnable = (Runnable) this.f2200e.remove(c0324y);
        }
        if (runnable != null) {
            this.f2196a.b(runnable);
        }
    }

    public final void c(final C0324y c0324y) {
        Intrinsics.checkNotNullParameter(c0324y, "token");
        Runnable runnable = new Runnable() { // from class: R0.c
            @Override // java.lang.Runnable
            public final void run() {
                d.d(d.this, c0324y);
            }
        };
        synchronized (this.f2199d) {
        }
        this.f2196a.a(this.f2198c, runnable);
    }

    public d(G g5, M m5, long j5) {
        Intrinsics.checkNotNullParameter(g5, "runnableScheduler");
        Intrinsics.checkNotNullParameter(m5, "launcher");
        this.f2196a = g5;
        this.f2197b = m5;
        this.f2198c = j5;
        this.f2199d = new Object();
        this.f2200e = new LinkedHashMap();
    }

    public /* synthetic */ d(G g5, M m5, long j5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(g5, m5, (i5 & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j5);
    }
}
