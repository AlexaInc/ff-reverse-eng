package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class E implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: b, reason: collision with root package name */
    public static final Z7.E.b f6078b = new Z7.E.b(null);

    /* renamed from: a, reason: collision with root package name */
    private java.io.Reader f6079a;

    public static final class a extends java.io.Reader implements java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final o8.InterfaceC3067g f6080a;

        /* renamed from: b, reason: collision with root package name */
        private final java.nio.charset.Charset f6081b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6082c;

        /* renamed from: d, reason: collision with root package name */
        private java.io.Reader f6083d;

        public a(o8.InterfaceC3067g source, java.nio.charset.Charset charset) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
            this.f6080a = source;
            this.f6081b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            kotlin.Unit unit;
            this.f6082c = true;
            java.io.Reader reader = this.f6083d;
            if (reader != null) {
                reader.close();
                unit = kotlin.Unit.f27331a;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.f6080a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cbuf, "cbuf");
            if (this.f6082c) {
                throw new java.io.IOException("Stream closed");
            }
            java.io.Reader reader = this.f6083d;
            if (reader == null) {
                reader = new java.io.InputStreamReader(this.f6080a.F2(), a8.d.J(this.f6080a, this.f6081b));
                this.f6083d = reader;
            }
            return reader.read(cbuf, i9, i10);
        }
    }

    public static final class b {

        public static final class a extends Z7.E {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Z7.x f6084c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f6085d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ o8.InterfaceC3067g f6086e;

            a(Z7.x xVar, long j9, o8.InterfaceC3067g interfaceC3067g) {
                this.f6084c = xVar;
                this.f6085d = j9;
                this.f6086e = interfaceC3067g;
            }

            @Override // Z7.E
            public long e() {
                return this.f6085d;
            }

            @Override // Z7.E
            public Z7.x f() {
                return this.f6084c;
            }

            @Override // Z7.E
            public o8.InterfaceC3067g h() {
                return this.f6086e;
            }
        }

        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Z7.E d(Z7.E.b bVar, byte[] bArr, Z7.x xVar, int i9, java.lang.Object obj) {
            if ((i9 & 1) != 0) {
                xVar = null;
            }
            return bVar.c(bArr, xVar);
        }

        public final Z7.E a(Z7.x xVar, long j9, o8.InterfaceC3067g content) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
            return b(content, xVar, j9);
        }

        public final Z7.E b(o8.InterfaceC3067g interfaceC3067g, Z7.x xVar, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interfaceC3067g, "<this>");
            return new Z7.E.b.a(xVar, j9, interfaceC3067g);
        }

        public final Z7.E c(byte[] bArr, Z7.x xVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
            return b(new o8.C3065e().R1(bArr), xVar, bArr.length);
        }

        private b() {
        }
    }

    private final java.nio.charset.Charset d() {
        java.nio.charset.Charset c9;
        Z7.x f9 = f();
        return (f9 == null || (c9 = f9.c(kotlin.text.Charsets.UTF_8)) == null) ? kotlin.text.Charsets.UTF_8 : c9;
    }

    public static final Z7.E g(Z7.x xVar, long j9, o8.InterfaceC3067g interfaceC3067g) {
        return f6078b.a(xVar, j9, interfaceC3067g);
    }

    public final java.io.InputStream a() {
        return h().F2();
    }

    public final byte[] b() {
        long e9 = e();
        if (e9 > 2147483647L) {
            throw new java.io.IOException("Cannot buffer entire body for content length: " + e9);
        }
        o8.InterfaceC3067g h9 = h();
        try {
            byte[] h02 = h9.h0();
            C7.b.a(h9, null);
            int length = h02.length;
            if (e9 == -1 || e9 == length) {
                return h02;
            }
            throw new java.io.IOException("Content-Length (" + e9 + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final java.io.Reader c() {
        java.io.Reader reader = this.f6079a;
        if (reader != null) {
            return reader;
        }
        Z7.E.a aVar = new Z7.E.a(h(), d());
        this.f6079a = aVar;
        return aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a8.d.m(h());
    }

    public abstract long e();

    public abstract Z7.x f();

    public abstract o8.InterfaceC3067g h();

    public final java.lang.String i() {
        o8.InterfaceC3067g h9 = h();
        try {
            java.lang.String Y02 = h9.Y0(a8.d.J(h9, d()));
            C7.b.a(h9, null);
            return Y02;
        } finally {
        }
    }
}
