package Z;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final Z.f.c f5875a;

    private interface c {
        android.net.Uri a();

        void b();

        android.net.Uri c();

        java.lang.Object d();

        android.content.ClipDescription getDescription();
    }

    public f(android.net.Uri uri, android.content.ClipDescription clipDescription, android.net.Uri uri2) {
        if (android.os.Build.VERSION.SDK_INT >= 25) {
            this.f5875a = new Z.f.a(uri, clipDescription, uri2);
        } else {
            this.f5875a = new Z.f.b(uri, clipDescription, uri2);
        }
    }

    public static Z.f f(java.lang.Object obj) {
        if (obj != null && android.os.Build.VERSION.SDK_INT >= 25) {
            return new Z.f(new Z.f.a(obj));
        }
        return null;
    }

    public android.net.Uri a() {
        return this.f5875a.a();
    }

    public android.content.ClipDescription b() {
        return this.f5875a.getDescription();
    }

    public android.net.Uri c() {
        return this.f5875a.c();
    }

    public void d() {
        this.f5875a.b();
    }

    public java.lang.Object e() {
        return this.f5875a.d();
    }

    private static final class a implements Z.f.c {

        /* renamed from: a, reason: collision with root package name */
        final android.view.inputmethod.InputContentInfo f5876a;

        a(java.lang.Object obj) {
            this.f5876a = (android.view.inputmethod.InputContentInfo) obj;
        }

        @Override // Z.f.c
        public android.net.Uri a() {
            return this.f5876a.getContentUri();
        }

        @Override // Z.f.c
        public void b() {
            this.f5876a.requestPermission();
        }

        @Override // Z.f.c
        public android.net.Uri c() {
            return this.f5876a.getLinkUri();
        }

        @Override // Z.f.c
        public java.lang.Object d() {
            return this.f5876a;
        }

        @Override // Z.f.c
        public android.content.ClipDescription getDescription() {
            return this.f5876a.getDescription();
        }

        a(android.net.Uri uri, android.content.ClipDescription clipDescription, android.net.Uri uri2) {
            this.f5876a = new android.view.inputmethod.InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private f(Z.f.c cVar) {
        this.f5875a = cVar;
    }

    private static final class b implements Z.f.c {

        /* renamed from: a, reason: collision with root package name */
        private final android.net.Uri f5877a;

        /* renamed from: b, reason: collision with root package name */
        private final android.content.ClipDescription f5878b;

        /* renamed from: c, reason: collision with root package name */
        private final android.net.Uri f5879c;

        b(android.net.Uri uri, android.content.ClipDescription clipDescription, android.net.Uri uri2) {
            this.f5877a = uri;
            this.f5878b = clipDescription;
            this.f5879c = uri2;
        }

        @Override // Z.f.c
        public android.net.Uri a() {
            return this.f5877a;
        }

        @Override // Z.f.c
        public android.net.Uri c() {
            return this.f5879c;
        }

        @Override // Z.f.c
        public java.lang.Object d() {
            return null;
        }

        @Override // Z.f.c
        public android.content.ClipDescription getDescription() {
            return this.f5878b;
        }

        @Override // Z.f.c
        public void b() {
        }
    }
}
