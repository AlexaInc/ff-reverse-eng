package R0;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    static final java.lang.String f3694e = P0.AbstractC0581u.i("DelayedWorkTracker");

    /* renamed from: a, reason: collision with root package name */
    final Q0.InterfaceC0603v f3695a;

    /* renamed from: b, reason: collision with root package name */
    private final P0.G f3696b;

    /* renamed from: c, reason: collision with root package name */
    private final P0.InterfaceC0563b f3697c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Map f3698d = new java.util.HashMap();

    /* renamed from: R0.a$a, reason: collision with other inner class name */
    class RunnableC0067a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Y0.w f3699a;

        RunnableC0067a(Y0.w wVar) {
            this.f3699a = wVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            P0.AbstractC0581u.e().a(R0.a.f3694e, "Scheduling work " + this.f3699a.f5712a);
            R0.a.this.f3695a.d(this.f3699a);
        }
    }

    public a(Q0.InterfaceC0603v interfaceC0603v, P0.G g9, P0.InterfaceC0563b interfaceC0563b) {
        this.f3695a = interfaceC0603v;
        this.f3696b = g9;
        this.f3697c = interfaceC0563b;
    }

    public void a(Y0.w wVar, long j9) {
        java.lang.Runnable runnable = (java.lang.Runnable) this.f3698d.remove(wVar.f5712a);
        if (runnable != null) {
            this.f3696b.b(runnable);
        }
        R0.a.RunnableC0067a runnableC0067a = new R0.a.RunnableC0067a(wVar);
        this.f3698d.put(wVar.f5712a, runnableC0067a);
        this.f3696b.a(j9 - this.f3697c.a(), runnableC0067a);
    }

    public void b(java.lang.String str) {
        java.lang.Runnable runnable = (java.lang.Runnable) this.f3698d.remove(str);
        if (runnable != null) {
            this.f3696b.b(runnable);
        }
    }
}
