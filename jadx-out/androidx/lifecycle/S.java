package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public class S {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.lifecycle.C0861t f10264a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f10265b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.lifecycle.S.a f10266c;

    public static final class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.C0861t f10267a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.lifecycle.AbstractC0853k.a f10268b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f10269c;

        public a(androidx.lifecycle.C0861t registry, androidx.lifecycle.AbstractC0853k.a event) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(registry, "registry");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
            this.f10267a = registry;
            this.f10268b = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10269c) {
                return;
            }
            this.f10267a.i(this.f10268b);
            this.f10269c = true;
        }
    }

    public S(androidx.lifecycle.r provider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
        this.f10264a = new androidx.lifecycle.C0861t(provider);
        this.f10265b = new android.os.Handler();
    }

    private final void f(androidx.lifecycle.AbstractC0853k.a aVar) {
        androidx.lifecycle.S.a aVar2 = this.f10266c;
        if (aVar2 != null) {
            aVar2.run();
        }
        androidx.lifecycle.S.a aVar3 = new androidx.lifecycle.S.a(this.f10264a, aVar);
        this.f10266c = aVar3;
        android.os.Handler handler = this.f10265b;
        kotlin.jvm.internal.Intrinsics.c(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    public androidx.lifecycle.AbstractC0853k a() {
        return this.f10264a;
    }

    public void b() {
        f(androidx.lifecycle.AbstractC0853k.a.ON_START);
    }

    public void c() {
        f(androidx.lifecycle.AbstractC0853k.a.ON_CREATE);
    }

    public void d() {
        f(androidx.lifecycle.AbstractC0853k.a.ON_STOP);
        f(androidx.lifecycle.AbstractC0853k.a.ON_DESTROY);
    }

    public void e() {
        f(androidx.lifecycle.AbstractC0853k.a.ON_START);
    }
}
