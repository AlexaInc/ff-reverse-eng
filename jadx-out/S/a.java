package S;

/* loaded from: /home/user/ff_apk/classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final S.l.c f3971a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.Executor f3972b;

    /* renamed from: S.a$a, reason: collision with other inner class name */
    class RunnableC0075a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ S.l.c f3973a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.graphics.Typeface f3974b;

        RunnableC0075a(S.l.c cVar, android.graphics.Typeface typeface) {
            this.f3973a = cVar;
            this.f3974b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3973a.b(this.f3974b);
        }
    }

    class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ S.l.c f3976a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3977b;

        b(S.l.c cVar, int i9) {
            this.f3976a = cVar;
            this.f3977b = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3976a.a(this.f3977b);
        }
    }

    a(S.l.c cVar, java.util.concurrent.Executor executor) {
        this.f3971a = cVar;
        this.f3972b = executor;
    }

    private void a(int i9) {
        this.f3972b.execute(new S.a.b(this.f3971a, i9));
    }

    private void c(android.graphics.Typeface typeface) {
        this.f3972b.execute(new S.a.RunnableC0075a(this.f3971a, typeface));
    }

    void b(S.k.e eVar) {
        if (eVar.a()) {
            c(eVar.f4006a);
        } else {
            a(eVar.f4007b);
        }
    }
}
