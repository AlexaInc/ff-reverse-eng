package B6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final B6.a.C0009a f158a;

    /* renamed from: B6.a$a, reason: collision with other inner class name */
    private static class C0009a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Set f159a = new java.util.HashSet();

        /* renamed from: b, reason: collision with root package name */
        private final android.app.Application f160b;

        /* renamed from: B6.a$a$a, reason: collision with other inner class name */
        class C0010a implements android.app.Application.ActivityLifecycleCallbacks {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ B6.a.b f161a;

            C0010a(B6.a.b bVar) {
                this.f161a = bVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
                this.f161a.a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(android.app.Activity activity) {
                this.f161a.b(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(android.app.Activity activity) {
                this.f161a.c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(android.app.Activity activity) {
                this.f161a.d(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {
                this.f161a.e(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(android.app.Activity activity) {
                this.f161a.f(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(android.app.Activity activity) {
                this.f161a.g(activity);
            }
        }

        C0009a(android.app.Application application) {
            this.f160b = application;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b(B6.a.b bVar) {
            if (this.f160b == null) {
                return false;
            }
            B6.a.C0009a.C0010a c0010a = new B6.a.C0009a.C0010a(bVar);
            this.f160b.registerActivityLifecycleCallbacks(c0010a);
            this.f159a.add(c0010a);
            return true;
        }
    }

    public a(android.content.Context context) {
        this.f158a = new B6.a.C0009a((android.app.Application) context.getApplicationContext());
    }

    public boolean a(B6.a.b bVar) {
        B6.a.C0009a c0009a = this.f158a;
        return c0009a != null && c0009a.b(bVar);
    }

    public static abstract class b {
        public abstract void f(android.app.Activity activity);

        public void b(android.app.Activity activity) {
        }

        public void c(android.app.Activity activity) {
        }

        public void d(android.app.Activity activity) {
        }

        public void g(android.app.Activity activity) {
        }

        public void a(android.app.Activity activity, android.os.Bundle bundle) {
        }

        public void e(android.app.Activity activity, android.os.Bundle bundle) {
        }
    }
}
