package H6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f1499a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f1500b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f1501c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1502d;

    /* renamed from: e, reason: collision with root package name */
    private final long f1503e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f1504f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f1505a = "";

        /* renamed from: b, reason: collision with root package name */
        private boolean f1506b = true;

        /* renamed from: c, reason: collision with root package name */
        private java.util.Map f1507c = new java.util.HashMap();

        /* renamed from: d, reason: collision with root package name */
        private int f1508d = com.google.protobuf.Reader.READ_DONE;

        /* renamed from: e, reason: collision with root package name */
        private long f1509e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f1510f;

        public H6.v.a a(java.lang.String key, android.net.Uri fileUri, java.lang.String fileName) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileUri, "fileUri");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileName, "fileName");
            this.f1507c.put(key, new M6.b.a(fileUri, fileName));
            return this;
        }

        public H6.v b() {
            return new H6.v(this);
        }

        public final java.util.Map c() {
            return this.f1507c;
        }

        public final int d() {
            return this.f1508d;
        }

        public final long e() {
            return this.f1509e;
        }

        public final java.lang.String f() {
            return this.f1505a;
        }

        public final boolean g() {
            return this.f1510f;
        }

        public final boolean h() {
            return this.f1506b;
        }

        public H6.v.a i(int i9) {
            this.f1508d = i9;
            return this;
        }

        public H6.v.a j(long j9) {
            this.f1509e = j9;
            return this;
        }

        public H6.v.a k(java.lang.String url) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            this.f1505a = url;
            return this;
        }
    }

    protected v(H6.v.a b9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(b9, "b");
        if (kotlin.text.StringsKt.b0(b9.f())) {
            throw new java.lang.IllegalArgumentException("Illegal url value: " + b9.f());
        }
        if (b9.e() < 0) {
            throw new java.lang.IllegalArgumentException("Illegal timeout value: " + b9.e());
        }
        if (!b9.h()) {
            java.util.Map c9 = b9.c();
            if (!c9.isEmpty()) {
                java.util.Iterator it = c9.entrySet().iterator();
                if (it.hasNext()) {
                    ((java.util.Map.Entry) it.next()).getValue();
                    throw new java.lang.IllegalStateException("Non multipart calls should consist of text arguments only");
                }
            }
        }
        this.f1499a = b9.f();
        this.f1500b = b9.h();
        this.f1501c = b9.c();
        this.f1502d = b9.d();
        this.f1503e = b9.e();
        this.f1504f = b9.g();
    }

    public final java.util.Map a() {
        return this.f1501c;
    }

    public final int b() {
        return this.f1502d;
    }

    public final long c() {
        return this.f1503e;
    }

    public final java.lang.String d() {
        return this.f1499a;
    }

    public final boolean e() {
        return this.f1500b;
    }
}
