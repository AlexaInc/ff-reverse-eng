package w5;

/* renamed from: w5.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C3377i implements w5.InterfaceC3372d {

    /* renamed from: d, reason: collision with root package name */
    private static final java.nio.charset.Charset f31929d = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final java.io.File f31930a;

    /* renamed from: b, reason: collision with root package name */
    private final int f31931b;

    /* renamed from: c, reason: collision with root package name */
    private w5.C3376h f31932c;

    /* renamed from: w5.i$a */
    class a implements w5.C3376h.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f31933a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f31934b;

        a(byte[] bArr, int[] iArr) {
            this.f31933a = bArr;
            this.f31934b = iArr;
        }

        @Override // w5.C3376h.d
        public void a(java.io.InputStream inputStream, int i9) {
            try {
                inputStream.read(this.f31933a, this.f31934b[0], i9);
                int[] iArr = this.f31934b;
                iArr[0] = iArr[0] + i9;
            } finally {
                inputStream.close();
            }
        }
    }

    /* renamed from: w5.i$b */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        public final byte[] f31936a;

        /* renamed from: b, reason: collision with root package name */
        public final int f31937b;

        b(byte[] bArr, int i9) {
            this.f31936a = bArr;
            this.f31937b = i9;
        }
    }

    C3377i(java.io.File file, int i9) {
        this.f31930a = file;
        this.f31931b = i9;
    }

    private void f(long j9, java.lang.String str) {
        if (this.f31932c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i9 = this.f31931b / 4;
            if (str.length() > i9) {
                str = "..." + str.substring(str.length() - i9);
            }
            this.f31932c.e(java.lang.String.format(java.util.Locale.US, "%d %s%n", java.lang.Long.valueOf(j9), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f31929d));
            while (!this.f31932c.k() && this.f31932c.A() > this.f31931b) {
                this.f31932c.t();
            }
        } catch (java.io.IOException e9) {
            s5.f.f().e("There was a problem writing to the Crashlytics log.", e9);
        }
    }

    private w5.C3377i.b g() {
        if (!this.f31930a.exists()) {
            return null;
        }
        h();
        w5.C3376h c3376h = this.f31932c;
        if (c3376h == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[c3376h.A()];
        try {
            this.f31932c.i(new w5.C3377i.a(bArr, iArr));
        } catch (java.io.IOException e9) {
            s5.f.f().e("A problem occurred while reading the Crashlytics log file.", e9);
        }
        return new w5.C3377i.b(bArr, iArr[0]);
    }

    private void h() {
        if (this.f31932c == null) {
            try {
                this.f31932c = new w5.C3376h(this.f31930a);
            } catch (java.io.IOException e9) {
                s5.f.f().e("Could not open log file: " + this.f31930a, e9);
            }
        }
    }

    @Override // w5.InterfaceC3372d
    public void a() {
        com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(this.f31932c, "There was a problem closing the Crashlytics log file.");
        this.f31932c = null;
    }

    @Override // w5.InterfaceC3372d
    public java.lang.String b() {
        byte[] c9 = c();
        if (c9 != null) {
            return new java.lang.String(c9, f31929d);
        }
        return null;
    }

    @Override // w5.InterfaceC3372d
    public byte[] c() {
        w5.C3377i.b g9 = g();
        if (g9 == null) {
            return null;
        }
        int i9 = g9.f31937b;
        byte[] bArr = new byte[i9];
        java.lang.System.arraycopy(g9.f31936a, 0, bArr, 0, i9);
        return bArr;
    }

    @Override // w5.InterfaceC3372d
    public void d() {
        a();
        this.f31930a.delete();
    }

    @Override // w5.InterfaceC3372d
    public void e(long j9, java.lang.String str) {
        h();
        f(j9, str);
    }
}
