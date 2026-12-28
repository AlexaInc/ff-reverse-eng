package S6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c implements S6.j {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4154a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f4155b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f4156c;

    /* renamed from: d, reason: collision with root package name */
    private final android.graphics.Point f4157d;

    /* renamed from: e, reason: collision with root package name */
    private final s7.InterfaceC3236i f4158e;

    static final class a extends G7.n implements kotlin.jvm.functions.Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final java.lang.String invoke() {
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format(java.util.Locale.US, "%s/%s-%s (Android %s; SDK %d; %s; %s %s; %s; %dx%d)", java.util.Arrays.copyOf(new java.lang.Object[]{S6.c.this.e(), S6.c.this.c(), S6.c.this.b(), android.os.Build.VERSION.RELEASE, java.lang.Integer.valueOf(android.os.Build.VERSION.SDK_INT), android.os.Build.CPU_ABI, android.os.Build.MANUFACTURER, android.os.Build.MODEL, java.lang.System.getProperty("user.language"), java.lang.Integer.valueOf(java.lang.Math.max(S6.c.this.d().x, S6.c.this.d().y)), java.lang.Integer.valueOf(java.lang.Math.min(S6.c.this.d().x, S6.c.this.d().y))}, 11));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            return S6.n.i(format);
        }
    }

    public c(java.lang.String prefix, java.lang.String appVersion, java.lang.String appBuild, android.graphics.Point displaySize) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appBuild, "appBuild");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(displaySize, "displaySize");
        this.f4154a = prefix;
        this.f4155b = appVersion;
        this.f4156c = appBuild;
        this.f4157d = displaySize;
        this.f4158e = s7.AbstractC3237j.a(new S6.c.a());
    }

    private final java.lang.String f() {
        return (java.lang.String) this.f4158e.getValue();
    }

    @Override // S6.j
    public java.lang.String a() {
        return f();
    }

    public final java.lang.String b() {
        return this.f4156c;
    }

    public final java.lang.String c() {
        return this.f4155b;
    }

    public final android.graphics.Point d() {
        return this.f4157d;
    }

    public final java.lang.String e() {
        return this.f4154a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S6.c)) {
            return false;
        }
        S6.c cVar = (S6.c) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f4154a, cVar.f4154a) && kotlin.jvm.internal.Intrinsics.a(this.f4155b, cVar.f4155b) && kotlin.jvm.internal.Intrinsics.a(this.f4156c, cVar.f4156c) && kotlin.jvm.internal.Intrinsics.a(this.f4157d, cVar.f4157d);
    }

    public int hashCode() {
        return (((((this.f4154a.hashCode() * 31) + this.f4155b.hashCode()) * 31) + this.f4156c.hashCode()) * 31) + this.f4157d.hashCode();
    }

    public java.lang.String toString() {
        return "DefaultUserAgent(prefix=" + this.f4154a + ", appVersion=" + this.f4155b + ", appBuild=" + this.f4156c + ", displaySize=" + this.f4157d + ')';
    }
}
