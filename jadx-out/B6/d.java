package B6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    protected final B6.d.c f172a;

    /* renamed from: b, reason: collision with root package name */
    private final B6.f f173b;

    /* renamed from: c, reason: collision with root package name */
    private final com.twitter.sdk.android.core.k f174c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.ExecutorService f175d;

    /* renamed from: e, reason: collision with root package name */
    private final B6.e f176e;

    class a extends B6.a.b {
        a() {
        }

        @Override // B6.a.b
        public void f(android.app.Activity activity) {
            B6.d.this.b();
        }
    }

    class b implements java.lang.Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            B6.d.this.c();
        }
    }

    protected static class c {

        /* renamed from: a, reason: collision with root package name */
        public boolean f179a;

        /* renamed from: b, reason: collision with root package name */
        public long f180b;

        /* renamed from: c, reason: collision with root package name */
        private final java.util.Calendar f181c = java.util.Calendar.getInstance(j$.util.DesugarTimeZone.getTimeZone("UTC"));

        private boolean c(long j9, long j10) {
            this.f181c.setTimeInMillis(j9);
            int i9 = this.f181c.get(6);
            int i10 = this.f181c.get(1);
            this.f181c.setTimeInMillis(j10);
            return i9 == this.f181c.get(6) && i10 == this.f181c.get(1);
        }

        public synchronized boolean a(long j9) {
            long j10 = this.f180b;
            boolean z9 = j9 - j10 > 21600000;
            boolean c9 = c(j9, j10);
            if (this.f179a || (!z9 && c9)) {
                return false;
            }
            this.f179a = true;
            return true;
        }

        public synchronized void b(long j9) {
            this.f179a = false;
            this.f180b = j9;
        }
    }

    public d(com.twitter.sdk.android.core.k kVar, java.util.concurrent.ExecutorService executorService, B6.e eVar) {
        this(kVar, new B6.f(), executorService, new B6.d.c(), eVar);
    }

    public void a(B6.a aVar) {
        aVar.a(new B6.d.a());
    }

    public void b() {
        com.twitter.sdk.android.core.j c9 = this.f174c.c();
        long a9 = this.f173b.a();
        if (c9 == null || !this.f172a.a(a9)) {
            return;
        }
        this.f175d.submit(new B6.d.b());
    }

    protected void c() {
        java.util.Iterator it = this.f174c.b().values().iterator();
        while (it.hasNext()) {
            this.f176e.a((com.twitter.sdk.android.core.j) it.next());
        }
        this.f172a.b(this.f173b.a());
    }

    d(com.twitter.sdk.android.core.k kVar, B6.f fVar, java.util.concurrent.ExecutorService executorService, B6.d.c cVar, B6.e eVar) {
        this.f173b = fVar;
        this.f174c = kVar;
        this.f175d = executorService;
        this.f172a = cVar;
        this.f176e = eVar;
    }
}
