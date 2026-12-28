package a1;

import O7.E;
import O7.j0;
import Z0.C;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d implements c {

    /* renamed from: a, reason: collision with root package name */
    private final C f3729a;

    /* renamed from: b, reason: collision with root package name */
    private final E f3730b;

    /* renamed from: c, reason: collision with root package name */
    final Handler f3731c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    private final Executor f3732d = new a();

    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            d.this.f3731c.post(runnable);
        }
    }

    public d(Executor executor) {
        C c5 = new C(executor);
        this.f3729a = c5;
        this.f3730b = j0.b(c5);
    }

    @Override // a1.c
    public E a() {
        return this.f3730b;
    }

    @Override // a1.c
    public Executor b() {
        return this.f3732d;
    }

    @Override // a1.c
    public /* synthetic */ void d(Runnable runnable) {
        b.a(this, runnable);
    }

    @Override // a1.c
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C c() {
        return this.f3729a;
    }
}
