package W;

/* renamed from: W.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0666d {

    /* renamed from: a, reason: collision with root package name */
    private final W.C0666d.f f5237a;

    /* renamed from: W.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final W.C0666d.c f5238a;

        public a(android.content.ClipData clipData, int i9) {
            if (android.os.Build.VERSION.SDK_INT >= 31) {
                this.f5238a = new W.C0666d.b(clipData, i9);
            } else {
                this.f5238a = new W.C0666d.C0115d(clipData, i9);
            }
        }

        public W.C0666d a() {
            return this.f5238a.build();
        }

        public W.C0666d.a b(android.os.Bundle bundle) {
            this.f5238a.setExtras(bundle);
            return this;
        }

        public W.C0666d.a c(int i9) {
            this.f5238a.b(i9);
            return this;
        }

        public W.C0666d.a d(android.net.Uri uri) {
            this.f5238a.a(uri);
            return this;
        }
    }

    /* renamed from: W.d$b */
    private static final class b implements W.C0666d.c {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.ContentInfo.Builder f5239a;

        b(android.content.ClipData clipData, int i9) {
            this.f5239a = W.AbstractC0672g.a(clipData, i9);
        }

        @Override // W.C0666d.c
        public void a(android.net.Uri uri) {
            this.f5239a.setLinkUri(uri);
        }

        @Override // W.C0666d.c
        public void b(int i9) {
            this.f5239a.setFlags(i9);
        }

        @Override // W.C0666d.c
        public W.C0666d build() {
            android.view.ContentInfo build;
            build = this.f5239a.build();
            return new W.C0666d(new W.C0666d.e(build));
        }

        @Override // W.C0666d.c
        public void setExtras(android.os.Bundle bundle) {
            this.f5239a.setExtras(bundle);
        }
    }

    /* renamed from: W.d$c */
    private interface c {
        void a(android.net.Uri uri);

        void b(int i9);

        W.C0666d build();

        void setExtras(android.os.Bundle bundle);
    }

    /* renamed from: W.d$d, reason: collision with other inner class name */
    private static final class C0115d implements W.C0666d.c {

        /* renamed from: a, reason: collision with root package name */
        android.content.ClipData f5240a;

        /* renamed from: b, reason: collision with root package name */
        int f5241b;

        /* renamed from: c, reason: collision with root package name */
        int f5242c;

        /* renamed from: d, reason: collision with root package name */
        android.net.Uri f5243d;

        /* renamed from: e, reason: collision with root package name */
        android.os.Bundle f5244e;

        C0115d(android.content.ClipData clipData, int i9) {
            this.f5240a = clipData;
            this.f5241b = i9;
        }

        @Override // W.C0666d.c
        public void a(android.net.Uri uri) {
            this.f5243d = uri;
        }

        @Override // W.C0666d.c
        public void b(int i9) {
            this.f5242c = i9;
        }

        @Override // W.C0666d.c
        public W.C0666d build() {
            return new W.C0666d(new W.C0666d.g(this));
        }

        @Override // W.C0666d.c
        public void setExtras(android.os.Bundle bundle) {
            this.f5244e = bundle;
        }
    }

    /* renamed from: W.d$e */
    private static final class e implements W.C0666d.f {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.ContentInfo f5245a;

        e(android.view.ContentInfo contentInfo) {
            this.f5245a = W.AbstractC0664c.a(V.g.g(contentInfo));
        }

        @Override // W.C0666d.f
        public android.content.ClipData a() {
            android.content.ClipData clip;
            clip = this.f5245a.getClip();
            return clip;
        }

        @Override // W.C0666d.f
        public int b() {
            int flags;
            flags = this.f5245a.getFlags();
            return flags;
        }

        @Override // W.C0666d.f
        public android.view.ContentInfo c() {
            return this.f5245a;
        }

        @Override // W.C0666d.f
        public int d() {
            int source;
            source = this.f5245a.getSource();
            return source;
        }

        public java.lang.String toString() {
            return "ContentInfoCompat{" + this.f5245a + "}";
        }
    }

    /* renamed from: W.d$f */
    private interface f {
        android.content.ClipData a();

        int b();

        android.view.ContentInfo c();

        int d();
    }

    /* renamed from: W.d$g */
    private static final class g implements W.C0666d.f {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.ClipData f5246a;

        /* renamed from: b, reason: collision with root package name */
        private final int f5247b;

        /* renamed from: c, reason: collision with root package name */
        private final int f5248c;

        /* renamed from: d, reason: collision with root package name */
        private final android.net.Uri f5249d;

        /* renamed from: e, reason: collision with root package name */
        private final android.os.Bundle f5250e;

        g(W.C0666d.C0115d c0115d) {
            this.f5246a = (android.content.ClipData) V.g.g(c0115d.f5240a);
            this.f5247b = V.g.c(c0115d.f5241b, 0, 5, "source");
            this.f5248c = V.g.f(c0115d.f5242c, 1);
            this.f5249d = c0115d.f5243d;
            this.f5250e = c0115d.f5244e;
        }

        @Override // W.C0666d.f
        public android.content.ClipData a() {
            return this.f5246a;
        }

        @Override // W.C0666d.f
        public int b() {
            return this.f5248c;
        }

        @Override // W.C0666d.f
        public android.view.ContentInfo c() {
            return null;
        }

        @Override // W.C0666d.f
        public int d() {
            return this.f5247b;
        }

        public java.lang.String toString() {
            java.lang.String str;
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f5246a.getDescription());
            sb.append(", source=");
            sb.append(W.C0666d.e(this.f5247b));
            sb.append(", flags=");
            sb.append(W.C0666d.a(this.f5248c));
            if (this.f5249d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f5249d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f5250e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    C0666d(W.C0666d.f fVar) {
        this.f5237a = fVar;
    }

    static java.lang.String a(int i9) {
        return (i9 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : java.lang.String.valueOf(i9);
    }

    static java.lang.String e(int i9) {
        return i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? java.lang.String.valueOf(i9) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static W.C0666d g(android.view.ContentInfo contentInfo) {
        return new W.C0666d(new W.C0666d.e(contentInfo));
    }

    public android.content.ClipData b() {
        return this.f5237a.a();
    }

    public int c() {
        return this.f5237a.b();
    }

    public int d() {
        return this.f5237a.d();
    }

    public android.view.ContentInfo f() {
        android.view.ContentInfo c9 = this.f5237a.c();
        j$.util.Objects.requireNonNull(c9);
        return W.AbstractC0664c.a(c9);
    }

    public java.lang.String toString() {
        return this.f5237a.toString();
    }
}
