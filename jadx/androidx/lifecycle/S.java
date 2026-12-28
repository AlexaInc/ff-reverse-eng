package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.AbstractC0515k;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class S {

    /* renamed from: a, reason: collision with root package name */
    private final C0523t f7298a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f7299b;

    /* renamed from: c, reason: collision with root package name */
    private a f7300c;

    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final C0523t f7301a;

        /* renamed from: b, reason: collision with root package name */
        private final AbstractC0515k.a f7302b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f7303c;

        public a(C0523t c0523t, AbstractC0515k.a aVar) {
            Intrinsics.checkNotNullParameter(c0523t, "registry");
            Intrinsics.checkNotNullParameter(aVar, "event");
            this.f7301a = c0523t;
            this.f7302b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7303c) {
                return;
            }
            this.f7301a.i(this.f7302b);
            this.f7303c = true;
        }
    }

    public S(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "provider");
        this.f7298a = new C0523t(rVar);
        this.f7299b = new Handler();
    }

    private final void f(AbstractC0515k.a aVar) {
        a aVar2 = this.f7300c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f7298a, aVar);
        this.f7300c = aVar3;
        Handler handler = this.f7299b;
        Intrinsics.c(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    public AbstractC0515k a() {
        return this.f7298a;
    }

    public void b() {
        f(AbstractC0515k.a.ON_START);
    }

    public void c() {
        f(AbstractC0515k.a.ON_CREATE);
    }

    public void d() {
        f(AbstractC0515k.a.ON_STOP);
        f(AbstractC0515k.a.ON_DESTROY);
    }

    public void e() {
        f(AbstractC0515k.a.ON_START);
    }
}
