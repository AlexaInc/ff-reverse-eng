package W1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    /* renamed from: i, reason: collision with root package name */
    public static final W1.c.a f5393i = new W1.c.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f5394a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5395b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5396c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f5397d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f5398e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f5399f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f5400g;

    /* renamed from: h, reason: collision with root package name */
    private final int f5401h;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* renamed from: b, reason: collision with root package name */
        public static final W1.c.b f5402b = new W1.c.b("ID", 0, 1);

        /* renamed from: c, reason: collision with root package name */
        public static final W1.c.b f5403c = new W1.c.b("TEXT", 1, 2);

        /* renamed from: d, reason: collision with root package name */
        public static final W1.c.b f5404d = new W1.c.b("TAG", 2, 4);

        /* renamed from: e, reason: collision with root package name */
        public static final W1.c.b f5405e = new W1.c.b("DESCRIPTION", 3, 8);

        /* renamed from: f, reason: collision with root package name */
        public static final W1.c.b f5406f = new W1.c.b("HINT", 4, 16);

        /* renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ W1.c.b[] f5407g;

        /* renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f5408h;

        /* renamed from: a, reason: collision with root package name */
        private final int f5409a;

        static {
            W1.c.b[] a9 = a();
            f5407g = a9;
            f5408h = y7.AbstractC3489b.a(a9);
        }

        private b(java.lang.String str, int i9, int i10) {
            this.f5409a = i10;
        }

        private static final /* synthetic */ W1.c.b[] a() {
            return new W1.c.b[]{f5402b, f5403c, f5404d, f5405e, f5406f};
        }

        public static W1.c.b valueOf(java.lang.String str) {
            return (W1.c.b) java.lang.Enum.valueOf(W1.c.b.class, str);
        }

        public static W1.c.b[] values() {
            return (W1.c.b[]) f5407g.clone();
        }

        public final int b() {
            return this.f5409a;
        }
    }

    public c(org.json.JSONObject component) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(component, "component");
        java.lang.String string = component.getString("class_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f5394a = string;
        this.f5395b = component.optInt("index", -1);
        this.f5396c = component.optInt("id");
        java.lang.String optString = component.optString("text");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        this.f5397d = optString;
        java.lang.String optString2 = component.optString("tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        this.f5398e = optString2;
        java.lang.String optString3 = component.optString("description");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
        this.f5399f = optString3;
        java.lang.String optString4 = component.optString("hint");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
        this.f5400g = optString4;
        this.f5401h = component.optInt("match_bitmask");
    }

    public final java.lang.String a() {
        return this.f5394a;
    }

    public final java.lang.String b() {
        return this.f5399f;
    }

    public final java.lang.String c() {
        return this.f5400g;
    }

    public final int d() {
        return this.f5396c;
    }

    public final int e() {
        return this.f5395b;
    }

    public final int f() {
        return this.f5401h;
    }

    public final java.lang.String g() {
        return this.f5398e;
    }

    public final java.lang.String h() {
        return this.f5397d;
    }
}
