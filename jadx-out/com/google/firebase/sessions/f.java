package com.google.firebase.sessions;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class f {

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.firebase.sessions.f.b f22524f = new com.google.firebase.sessions.f.b(null);

    /* renamed from: a, reason: collision with root package name */
    private final T5.I f22525a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.jvm.functions.Function0 f22526b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22527c;

    /* renamed from: d, reason: collision with root package name */
    private int f22528d;

    /* renamed from: e, reason: collision with root package name */
    private T5.x f22529e;

    /* synthetic */ class a extends G7.k implements kotlin.jvm.functions.Function0 {

        /* renamed from: a, reason: collision with root package name */
        public static final com.google.firebase.sessions.f.a f22530a = new com.google.firebase.sessions.f.a();

        a() {
            super(0, java.util.UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final java.util.UUID invoke() {
            return java.util.UUID.randomUUID();
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.google.firebase.sessions.f a() {
            return ((com.google.firebase.sessions.b) com.google.firebase.l.a(com.google.firebase.c.f21838a).get(com.google.firebase.sessions.b.class)).a();
        }

        private b() {
        }
    }

    public f(T5.I timeProvider, kotlin.jvm.functions.Function0 uuidGenerator) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.f22525a = timeProvider;
        this.f22526b = uuidGenerator;
        this.f22527c = b();
        this.f22528d = -1;
    }

    private final java.lang.String b() {
        java.lang.String uuid = ((java.util.UUID) this.f22526b.invoke()).toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uuid, "uuidGenerator().toString()");
        java.lang.String lowerCase = kotlin.text.StringsKt.F(uuid, "-", "", false, 4, null).toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final T5.x a() {
        int i9 = this.f22528d + 1;
        this.f22528d = i9;
        this.f22529e = new T5.x(i9 == 0 ? this.f22527c : b(), this.f22527c, this.f22528d, this.f22525a.a());
        return c();
    }

    public final T5.x c() {
        T5.x xVar = this.f22529e;
        if (xVar != null) {
            return xVar;
        }
        kotlin.jvm.internal.Intrinsics.q("currentSession");
        return null;
    }

    public /* synthetic */ f(T5.I i9, kotlin.jvm.functions.Function0 function0, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, (i10 & 2) != 0 ? com.google.firebase.sessions.f.a.f22530a : function0);
    }
}
