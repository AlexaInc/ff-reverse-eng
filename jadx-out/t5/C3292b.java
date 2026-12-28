package t5;

/* renamed from: t5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3292b implements t5.InterfaceC3291a, com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger {

    /* renamed from: a, reason: collision with root package name */
    private final t5.C3294d f30816a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30817b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.TimeUnit f30818c;

    /* renamed from: e, reason: collision with root package name */
    private java.util.concurrent.CountDownLatch f30820e;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Object f30819d = new java.lang.Object();

    /* renamed from: f, reason: collision with root package name */
    private boolean f30821f = false;

    public C3292b(t5.C3294d c3294d, int i9, java.util.concurrent.TimeUnit timeUnit) {
        this.f30816a = c3294d;
        this.f30817b = i9;
        this.f30818c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void a(java.lang.String str, android.os.Bundle bundle) {
        synchronized (this.f30819d) {
            try {
                s5.f.f().i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f30820e = new java.util.concurrent.CountDownLatch(1);
                this.f30821f = false;
                this.f30816a.a(str, bundle);
                s5.f.f().i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f30820e.await(this.f30817b, this.f30818c)) {
                        this.f30821f = true;
                        s5.f.f().i("App exception callback received from Analytics listener.");
                    } else {
                        s5.f.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (java.lang.InterruptedException unused) {
                    s5.f.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f30820e = null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // t5.InterfaceC3291a
    public void b(java.lang.String str, android.os.Bundle bundle) {
        java.util.concurrent.CountDownLatch countDownLatch = this.f30820e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
