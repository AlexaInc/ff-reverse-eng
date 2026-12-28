package t3;

/* renamed from: t3.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3269e extends v0.AbstractC3332a implements x3.InterfaceC3430m {

    /* renamed from: o, reason: collision with root package name */
    private final java.util.concurrent.Semaphore f30805o;

    /* renamed from: p, reason: collision with root package name */
    private final java.util.Set f30806p;

    public C3269e(android.content.Context context, java.util.Set set) {
        super(context);
        this.f30805o = new java.util.concurrent.Semaphore(0);
        this.f30806p = set;
    }

    @Override // v0.AbstractC3332a
    public final /* bridge */ /* synthetic */ java.lang.Object C() {
        java.util.Iterator it = this.f30806p.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            if (((com.google.android.gms.common.api.c) it.next()).e(this)) {
                i9++;
            }
        }
        try {
            this.f30805o.tryAcquire(i9, 5L, java.util.concurrent.TimeUnit.SECONDS);
            return null;
        } catch (java.lang.InterruptedException e9) {
            android.util.Log.i("GACSignInLoader", "Unexpected InterruptedException", e9);
            java.lang.Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // v0.AbstractC3333b
    protected final void p() {
        this.f30805o.drainPermits();
        h();
    }
}
