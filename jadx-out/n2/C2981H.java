package n2;

/* renamed from: n2.H, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2981H {

    /* renamed from: e, reason: collision with root package name */
    public static final n2.C2981H.a f29405e = new n2.C2981H.a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.HashMap f29406f = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final R1.B f29407a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f29408b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.StringBuilder f29409c;

    /* renamed from: d, reason: collision with root package name */
    private int f29410d;

    /* renamed from: n2.H$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final synchronized java.lang.String f(java.lang.String str) {
            java.lang.String str2;
            str2 = str;
            for (java.util.Map.Entry entry : n2.C2981H.f29406f.entrySet()) {
                str2 = kotlin.text.StringsKt.F(str2, (java.lang.String) entry.getKey(), (java.lang.String) entry.getValue(), false, 4, null);
            }
            return str2;
        }

        public final void a(R1.B behavior, int i9, java.lang.String tag, java.lang.String string) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(behavior, "behavior");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
            if (com.facebook.e.H(behavior)) {
                java.lang.String f9 = f(string);
                if (!kotlin.text.StringsKt.J(tag, "FacebookSDK.", false, 2, null)) {
                    tag = "FacebookSDK." + tag;
                }
                android.util.Log.println(i9, tag, f9);
                if (behavior == R1.B.f3735f) {
                    new java.lang.Exception().printStackTrace();
                }
            }
        }

        public final void b(R1.B behavior, java.lang.String tag, java.lang.String string) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(behavior, "behavior");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
            a(behavior, 3, tag, string);
        }

        public final void c(R1.B behavior, java.lang.String tag, java.lang.String format, java.lang.Object... args) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(behavior, "behavior");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
            if (com.facebook.e.H(behavior)) {
                G7.G g9 = G7.G.f1234a;
                java.lang.Object[] copyOf = java.util.Arrays.copyOf(args, args.length);
                java.lang.String format2 = java.lang.String.format(format, java.util.Arrays.copyOf(copyOf, copyOf.length));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format2, "format(format, *args)");
                a(behavior, 3, tag, format2);
            }
        }

        public final synchronized void d(java.lang.String accessToken) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            if (!com.facebook.e.H(R1.B.f3731b)) {
                e(accessToken, "ACCESS_TOKEN_REMOVED");
            }
        }

        public final synchronized void e(java.lang.String original, java.lang.String replace) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(original, "original");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(replace, "replace");
            n2.C2981H.f29406f.put(original, replace);
        }

        private a() {
        }
    }

    public C2981H(R1.B behavior, java.lang.String tag) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(behavior, "behavior");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        this.f29410d = 3;
        this.f29407a = behavior;
        this.f29408b = "FacebookSDK." + n2.X.n(tag, "tag");
        this.f29409c = new java.lang.StringBuilder();
    }

    private final boolean g() {
        return com.facebook.e.H(this.f29407a);
    }

    public final void b(java.lang.String string) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        if (g()) {
            this.f29409c.append(string);
        }
    }

    public final void c(java.lang.String format, java.lang.Object... args) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        if (g()) {
            java.lang.StringBuilder sb = this.f29409c;
            G7.G g9 = G7.G.f1234a;
            java.lang.Object[] copyOf = java.util.Arrays.copyOf(args, args.length);
            java.lang.String format2 = java.lang.String.format(format, java.util.Arrays.copyOf(copyOf, copyOf.length));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format2, "format(format, *args)");
            sb.append(format2);
        }
    }

    public final void d(java.lang.String key, java.lang.Object value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        c("  %s:\t%s\n", key, value);
    }

    public final void e() {
        java.lang.String sb = this.f29409c.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        f(sb);
        this.f29409c = new java.lang.StringBuilder();
    }

    public final void f(java.lang.String string) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        f29405e.a(this.f29407a, this.f29410d, this.f29408b, string);
    }
}
