package R0;

import P0.AbstractC0299u;
import P0.G;
import P0.InterfaceC0281b;
import Q0.InterfaceC0321v;
import Y0.w;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    static final String f2170e = AbstractC0299u.i("DelayedWorkTracker");

    /* renamed from: a, reason: collision with root package name */
    final InterfaceC0321v f2171a;

    /* renamed from: b, reason: collision with root package name */
    private final G f2172b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC0281b f2173c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f2174d = new HashMap();

    /* renamed from: R0.a$a, reason: collision with other inner class name */
    class RunnableC0042a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f2175a;

        RunnableC0042a(w wVar) {
            this.f2175a = wVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0299u.e().a(a.f2170e, "Scheduling work " + this.f2175a.f3458a);
            a.this.f2171a.d(this.f2175a);
        }
    }

    public a(InterfaceC0321v interfaceC0321v, G g5, InterfaceC0281b interfaceC0281b) {
        this.f2171a = interfaceC0321v;
        this.f2172b = g5;
        this.f2173c = interfaceC0281b;
    }

    public void a(w wVar, long j5) {
        Runnable runnable = (Runnable) this.f2174d.remove(wVar.f3458a);
        if (runnable != null) {
            this.f2172b.b(runnable);
        }
        RunnableC0042a runnableC0042a = new RunnableC0042a(wVar);
        this.f2174d.put(wVar.f3458a, runnableC0042a);
        this.f2172b.a(j5 - this.f2173c.a(), runnableC0042a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f2174d.remove(str);
        if (runnable != null) {
            this.f2172b.b(runnable);
        }
    }
}
