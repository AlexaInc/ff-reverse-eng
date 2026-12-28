package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class C {

    /* renamed from: a, reason: collision with root package name */
    public static final Z7.C.a f6042a = new Z7.C.a(null);

    public static final class a {

        /* renamed from: Z7.C$a$a, reason: collision with other inner class name */
        public static final class C0129a extends Z7.C {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Z7.x f6043b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ java.io.File f6044c;

            C0129a(Z7.x xVar, java.io.File file) {
                this.f6043b = xVar;
                this.f6044c = file;
            }

            @Override // Z7.C
            public long a() {
                return this.f6044c.length();
            }

            @Override // Z7.C
            public Z7.x b() {
                return this.f6043b;
            }

            @Override // Z7.C
            public void i(o8.InterfaceC3066f sink) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
                o8.Z j9 = o8.K.j(this.f6044c);
                try {
                    sink.j2(j9);
                    C7.b.a(j9, null);
                } finally {
                }
            }
        }

        public static final class b extends Z7.C {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Z7.x f6045b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ o8.C3068h f6046c;

            b(Z7.x xVar, o8.C3068h c3068h) {
                this.f6045b = xVar;
                this.f6046c = c3068h;
            }

            @Override // Z7.C
            public long a() {
                return this.f6046c.D();
            }

            @Override // Z7.C
            public Z7.x b() {
                return this.f6045b;
            }

            @Override // Z7.C
            public void i(o8.InterfaceC3066f sink) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
                sink.u1(this.f6046c);
            }
        }

        public static final class c extends Z7.C {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Z7.x f6047b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f6048c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ byte[] f6049d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f6050e;

            c(Z7.x xVar, int i9, byte[] bArr, int i10) {
                this.f6047b = xVar;
                this.f6048c = i9;
                this.f6049d = bArr;
                this.f6050e = i10;
            }

            @Override // Z7.C
            public long a() {
                return this.f6048c;
            }

            @Override // Z7.C
            public Z7.x b() {
                return this.f6047b;
            }

            @Override // Z7.C
            public void i(o8.InterfaceC3066f sink) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
                sink.a1(this.f6049d, this.f6050e, this.f6048c);
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Z7.C j(Z7.C.a aVar, Z7.x xVar, byte[] bArr, int i9, int i10, int i11, java.lang.Object obj) {
            if ((i11 & 4) != 0) {
                i9 = 0;
            }
            if ((i11 & 8) != 0) {
                i10 = bArr.length;
            }
            return aVar.d(xVar, bArr, i9, i10);
        }

        public static /* synthetic */ Z7.C k(Z7.C.a aVar, byte[] bArr, Z7.x xVar, int i9, int i10, int i11, java.lang.Object obj) {
            if ((i11 & 1) != 0) {
                xVar = null;
            }
            if ((i11 & 2) != 0) {
                i9 = 0;
            }
            if ((i11 & 4) != 0) {
                i10 = bArr.length;
            }
            return aVar.i(bArr, xVar, i9, i10);
        }

        public final Z7.C a(Z7.x xVar, java.lang.String content) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
            return f(content, xVar);
        }

        public final Z7.C b(Z7.x xVar, o8.C3068h content) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
            return g(content, xVar);
        }

        public final Z7.C c(Z7.x xVar, byte[] content) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
            return j(this, xVar, content, 0, 0, 12, null);
        }

        public final Z7.C d(Z7.x xVar, byte[] content, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
            return i(content, xVar, i9, i10);
        }

        public final Z7.C e(java.io.File file, Z7.x xVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
            return new Z7.C.a.C0129a(xVar, file);
        }

        public final Z7.C f(java.lang.String str, Z7.x xVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            java.nio.charset.Charset charset = kotlin.text.Charsets.UTF_8;
            if (xVar != null) {
                java.nio.charset.Charset d9 = Z7.x.d(xVar, null, 1, null);
                if (d9 == null) {
                    xVar = Z7.x.f6387e.b(xVar + "; charset=utf-8");
                } else {
                    charset = d9;
                }
            }
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return i(bytes, xVar, 0, bytes.length);
        }

        public final Z7.C g(o8.C3068h c3068h, Z7.x xVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c3068h, "<this>");
            return new Z7.C.a.b(xVar, c3068h);
        }

        public final Z7.C h(byte[] bArr, Z7.x xVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
            return k(this, bArr, xVar, 0, 0, 6, null);
        }

        public final Z7.C i(byte[] bArr, Z7.x xVar, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
            a8.d.l(bArr.length, i9, i10);
            return new Z7.C.a.c(xVar, i10, bArr, i9);
        }

        private a() {
        }
    }

    public static final Z7.C c(Z7.x xVar, o8.C3068h c3068h) {
        return f6042a.b(xVar, c3068h);
    }

    public static final Z7.C d(Z7.x xVar, byte[] bArr) {
        return f6042a.c(xVar, bArr);
    }

    public static final Z7.C e(java.io.File file, Z7.x xVar) {
        return f6042a.e(file, xVar);
    }

    public static final Z7.C f(byte[] bArr, Z7.x xVar) {
        return f6042a.h(bArr, xVar);
    }

    public abstract long a();

    public abstract Z7.x b();

    public boolean g() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public abstract void i(o8.InterfaceC3066f interfaceC3066f);
}
