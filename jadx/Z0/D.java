package Z0;

import P0.AbstractC0299u;
import Q0.C0319t;
import Q0.C0324y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final C0319t f3604a;

    /* renamed from: b, reason: collision with root package name */
    private final C0324y f3605b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f3606c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3607d;

    public D(C0319t c0319t, C0324y c0324y, boolean z5, int i5) {
        Intrinsics.checkNotNullParameter(c0319t, "processor");
        Intrinsics.checkNotNullParameter(c0324y, "token");
        this.f3604a = c0319t;
        this.f3605b = c0324y;
        this.f3606c = z5;
        this.f3607d = i5;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean s5 = this.f3606c ? this.f3604a.s(this.f3605b, this.f3607d) : this.f3604a.t(this.f3605b, this.f3607d);
        AbstractC0299u.e().a(AbstractC0299u.i("StopWorkRunnable"), "StopWorkRunnable for " + this.f3605b.a().b() + "; Processor.stopWork = " + s5);
    }
}
