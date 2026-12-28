package S;

import S.k;
import S.l;
import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final l.c f2298a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f2299b;

    /* renamed from: S.a$a, reason: collision with other inner class name */
    class RunnableC0044a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l.c f2300a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f2301b;

        RunnableC0044a(l.c cVar, Typeface typeface) {
            this.f2300a = cVar;
            this.f2301b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2300a.b(this.f2301b);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l.c f2303a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2304b;

        b(l.c cVar, int i5) {
            this.f2303a = cVar;
            this.f2304b = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2303a.a(this.f2304b);
        }
    }

    a(l.c cVar, Executor executor) {
        this.f2298a = cVar;
        this.f2299b = executor;
    }

    private void a(int i5) {
        this.f2299b.execute(new b(this.f2298a, i5));
    }

    private void c(Typeface typeface) {
        this.f2299b.execute(new RunnableC0044a(this.f2298a, typeface));
    }

    void b(k.e eVar) {
        if (eVar.a()) {
            c(eVar.f2333a);
        } else {
            a(eVar.f2334b);
        }
    }
}
