package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class U {

    /* renamed from: h, reason: collision with root package name */
    public static final o8.U.a f29914h = new o8.U.a(null);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f29915a;

    /* renamed from: b, reason: collision with root package name */
    public int f29916b;

    /* renamed from: c, reason: collision with root package name */
    public int f29917c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f29918d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f29919e;

    /* renamed from: f, reason: collision with root package name */
    public o8.U f29920f;

    /* renamed from: g, reason: collision with root package name */
    public o8.U f29921g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public U() {
        this.f29915a = new byte[8192];
        this.f29919e = true;
        this.f29918d = false;
    }

    public final void a() {
        int i9;
        o8.U u9 = this.f29921g;
        if (u9 == this) {
            throw new java.lang.IllegalStateException("cannot compact");
        }
        kotlin.jvm.internal.Intrinsics.c(u9);
        if (u9.f29919e) {
            int i10 = this.f29917c - this.f29916b;
            o8.U u10 = this.f29921g;
            kotlin.jvm.internal.Intrinsics.c(u10);
            int i11 = 8192 - u10.f29917c;
            o8.U u11 = this.f29921g;
            kotlin.jvm.internal.Intrinsics.c(u11);
            if (u11.f29918d) {
                i9 = 0;
            } else {
                o8.U u12 = this.f29921g;
                kotlin.jvm.internal.Intrinsics.c(u12);
                i9 = u12.f29916b;
            }
            if (i10 > i11 + i9) {
                return;
            }
            o8.U u13 = this.f29921g;
            kotlin.jvm.internal.Intrinsics.c(u13);
            f(u13, i10);
            b();
            o8.V.b(this);
        }
    }

    public final o8.U b() {
        o8.U u9 = this.f29920f;
        if (u9 == this) {
            u9 = null;
        }
        o8.U u10 = this.f29921g;
        kotlin.jvm.internal.Intrinsics.c(u10);
        u10.f29920f = this.f29920f;
        o8.U u11 = this.f29920f;
        kotlin.jvm.internal.Intrinsics.c(u11);
        u11.f29921g = this.f29921g;
        this.f29920f = null;
        this.f29921g = null;
        return u9;
    }

    public final o8.U c(o8.U segment) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(segment, "segment");
        segment.f29921g = this;
        segment.f29920f = this.f29920f;
        o8.U u9 = this.f29920f;
        kotlin.jvm.internal.Intrinsics.c(u9);
        u9.f29921g = segment;
        this.f29920f = segment;
        return segment;
    }

    public final o8.U d() {
        this.f29918d = true;
        return new o8.U(this.f29915a, this.f29916b, this.f29917c, true, false);
    }

    public final o8.U e(int i9) {
        o8.U c9;
        if (i9 <= 0 || i9 > this.f29917c - this.f29916b) {
            throw new java.lang.IllegalArgumentException("byteCount out of range");
        }
        if (i9 >= 1024) {
            c9 = d();
        } else {
            c9 = o8.V.c();
            byte[] bArr = this.f29915a;
            byte[] bArr2 = c9.f29915a;
            int i10 = this.f29916b;
            kotlin.collections.AbstractC2701j.j(bArr, bArr2, 0, i10, i10 + i9, 2, null);
        }
        c9.f29917c = c9.f29916b + i9;
        this.f29916b += i9;
        o8.U u9 = this.f29921g;
        kotlin.jvm.internal.Intrinsics.c(u9);
        u9.c(c9);
        return c9;
    }

    public final void f(o8.U sink, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.f29919e) {
            throw new java.lang.IllegalStateException("only owner can write");
        }
        int i10 = sink.f29917c;
        if (i10 + i9 > 8192) {
            if (sink.f29918d) {
                throw new java.lang.IllegalArgumentException();
            }
            int i11 = sink.f29916b;
            if ((i10 + i9) - i11 > 8192) {
                throw new java.lang.IllegalArgumentException();
            }
            byte[] bArr = sink.f29915a;
            kotlin.collections.AbstractC2701j.j(bArr, bArr, 0, i11, i10, 2, null);
            sink.f29917c -= sink.f29916b;
            sink.f29916b = 0;
        }
        byte[] bArr2 = this.f29915a;
        byte[] bArr3 = sink.f29915a;
        int i12 = sink.f29917c;
        int i13 = this.f29916b;
        kotlin.collections.AbstractC2701j.f(bArr2, bArr3, i12, i13, i13 + i9);
        sink.f29917c += i9;
        this.f29916b += i9;
    }

    public U(byte[] data, int i9, int i10, boolean z9, boolean z10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        this.f29915a = data;
        this.f29916b = i9;
        this.f29917c = i10;
        this.f29918d = z9;
        this.f29919e = z10;
    }
}
