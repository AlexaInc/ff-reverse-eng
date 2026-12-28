package w5;

/* renamed from: w5.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3374f {

    /* renamed from: c, reason: collision with root package name */
    private static final w5.C3374f.b f31907c = new w5.C3374f.b();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.FileStore f31908a;

    /* renamed from: b, reason: collision with root package name */
    private w5.InterfaceC3372d f31909b;

    public C3374f(com.google.firebase.crashlytics.internal.persistence.FileStore fileStore) {
        this.f31908a = fileStore;
        this.f31909b = f31907c;
    }

    private java.io.File d(java.lang.String str) {
        return this.f31908a.q(str, "userlog");
    }

    public void a() {
        this.f31909b.d();
    }

    public byte[] b() {
        return this.f31909b.c();
    }

    public java.lang.String c() {
        return this.f31909b.b();
    }

    public final void e(java.lang.String str) {
        this.f31909b.a();
        this.f31909b = f31907c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    void f(java.io.File file, int i9) {
        this.f31909b = new w5.C3377i(file, i9);
    }

    public void g(long j9, java.lang.String str) {
        this.f31909b.e(j9, str);
    }

    public C3374f(com.google.firebase.crashlytics.internal.persistence.FileStore fileStore, java.lang.String str) {
        this(fileStore);
        e(str);
    }

    /* renamed from: w5.f$b */
    private static final class b implements w5.InterfaceC3372d {
        private b() {
        }

        @Override // w5.InterfaceC3372d
        public java.lang.String b() {
            return null;
        }

        @Override // w5.InterfaceC3372d
        public byte[] c() {
            return null;
        }

        @Override // w5.InterfaceC3372d
        public void a() {
        }

        @Override // w5.InterfaceC3372d
        public void d() {
        }

        @Override // w5.InterfaceC3372d
        public void e(long j9, java.lang.String str) {
        }
    }
}
