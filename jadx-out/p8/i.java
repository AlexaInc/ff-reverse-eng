package p8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final o8.Q f30196a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f30197b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f30198c;

    /* renamed from: d, reason: collision with root package name */
    private final long f30199d;

    /* renamed from: e, reason: collision with root package name */
    private final long f30200e;

    /* renamed from: f, reason: collision with root package name */
    private final long f30201f;

    /* renamed from: g, reason: collision with root package name */
    private final int f30202g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.Long f30203h;

    /* renamed from: i, reason: collision with root package name */
    private final long f30204i;

    /* renamed from: j, reason: collision with root package name */
    private final java.util.List f30205j;

    public i(o8.Q canonicalPath, boolean z9, java.lang.String comment, long j9, long j10, long j11, int i9, java.lang.Long l9, long j12) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(comment, "comment");
        this.f30196a = canonicalPath;
        this.f30197b = z9;
        this.f30198c = comment;
        this.f30199d = j9;
        this.f30200e = j10;
        this.f30201f = j11;
        this.f30202g = i9;
        this.f30203h = l9;
        this.f30204i = j12;
        this.f30205j = new java.util.ArrayList();
    }

    public final o8.Q a() {
        return this.f30196a;
    }

    public final java.util.List b() {
        return this.f30205j;
    }

    public final long c() {
        return this.f30200e;
    }

    public final int d() {
        return this.f30202g;
    }

    public final java.lang.Long e() {
        return this.f30203h;
    }

    public final long f() {
        return this.f30204i;
    }

    public final long g() {
        return this.f30201f;
    }

    public final boolean h() {
        return this.f30197b;
    }

    public /* synthetic */ i(o8.Q q9, boolean z9, java.lang.String str, long j9, long j10, long j11, int i9, java.lang.Long l9, long j12, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(q9, (i10 & 2) != 0 ? false : z9, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? -1L : j9, (i10 & 16) != 0 ? -1L : j10, (i10 & 32) != 0 ? -1L : j11, (i10 & 64) != 0 ? -1 : i9, (i10 & 128) != 0 ? null : l9, (i10 & 256) != 0 ? -1L : j12);
    }
}
