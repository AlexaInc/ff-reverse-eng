package S1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class F {

    /* renamed from: b, reason: collision with root package name */
    public static final S1.F.a f4044b = new S1.F.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final S1.s f4045a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final S1.F a(android.content.Context context, java.lang.String str) {
            return new S1.F(context, str);
        }

        public final S1.F b(java.lang.String activityName, java.lang.String str, com.facebook.AccessToken accessToken) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activityName, "activityName");
            return new S1.F(activityName, str, accessToken);
        }

        public final java.util.concurrent.Executor c() {
            return S1.s.f4121c.h();
        }

        public final S1.p.b d() {
            return S1.s.f4121c.j();
        }

        public final java.lang.String e() {
            return S1.s.f4121c.l();
        }

        public final void f(java.util.Map ud) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ud, "ud");
            S1.K.j(ud);
        }

        private a() {
        }
    }

    public F(S1.s loggerImpl) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
        this.f4045a = loggerImpl;
    }

    public final void a() {
        this.f4045a.j();
    }

    public final void b(android.os.Bundle parameters) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (((parameters.getInt("previous") & 2) != 0) || com.facebook.e.p()) {
            this.f4045a.o("fb_sdk_settings_changed", null, parameters);
        }
    }

    public final void c(java.lang.String str, double d9, android.os.Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f4045a.k(str, d9, bundle);
        }
    }

    public final void d(java.lang.String str, android.os.Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f4045a.l(str, bundle);
        }
    }

    public final void e(java.lang.String str, java.lang.String str2) {
        this.f4045a.n(str, str2);
    }

    public final void f(java.lang.String str) {
        if (com.facebook.e.p()) {
            this.f4045a.o(str, null, null);
        }
    }

    public final void g(java.lang.String str, android.os.Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f4045a.o(str, null, bundle);
        }
    }

    public final void h(java.lang.String str, java.lang.Double d9, android.os.Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f4045a.o(str, d9, bundle);
        }
    }

    public final void i(java.lang.String str, java.math.BigDecimal bigDecimal, java.util.Currency currency, android.os.Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f4045a.p(str, bigDecimal, currency, bundle);
        }
    }

    public final void j(java.math.BigDecimal bigDecimal, java.util.Currency currency, android.os.Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f4045a.r(bigDecimal, currency, bundle);
        }
    }

    public F(android.content.Context context) {
        this(new S1.s(context, (java.lang.String) null, (com.facebook.AccessToken) null));
    }

    public F(android.content.Context context, java.lang.String str) {
        this(new S1.s(context, str, (com.facebook.AccessToken) null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public F(java.lang.String activityName, java.lang.String str, com.facebook.AccessToken accessToken) {
        this(new S1.s(activityName, str, accessToken));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activityName, "activityName");
    }
}
