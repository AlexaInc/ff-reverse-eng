package S6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final S6.i.c f4184a;

    /* renamed from: b, reason: collision with root package name */
    private final long f4185b;

    /* renamed from: c, reason: collision with root package name */
    private final long f4186c;

    /* renamed from: d, reason: collision with root package name */
    private final float f4187d;

    /* renamed from: e, reason: collision with root package name */
    private final kotlin.jvm.functions.Function0 f4188e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final S6.i.a f4189b = new S6.i.a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final java.lang.Long invoke() {
            return java.lang.Long.valueOf(android.os.SystemClock.elapsedRealtime());
        }
    }

    public static final class b implements S6.i.c {

        /* renamed from: b, reason: collision with root package name */
        public static final S6.i.b.a f4190b = new S6.i.b.a(null);

        /* renamed from: a, reason: collision with root package name */
        private final s7.InterfaceC3236i f4191a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        /* renamed from: S6.i$b$b, reason: collision with other inner class name */
        static final class C0083b extends G7.n implements kotlin.jvm.functions.Function0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ android.content.Context f4192b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0083b(android.content.Context context) {
                super(0);
                this.f4192b = context;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final android.content.SharedPreferences invoke() {
                return this.f4192b.getSharedPreferences("rate_limit_backoff_storage", 0);
            }
        }

        public b(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            this.f4191a = s7.AbstractC3237j.a(new S6.i.b.C0083b(context));
        }

        private final android.content.SharedPreferences e() {
            return (android.content.SharedPreferences) this.f4191a.getValue();
        }

        @Override // S6.i.c
        public void a(java.lang.String token) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
            e().edit().remove(token).remove("count#" + token).apply();
        }

        @Override // S6.i.c
        public synchronized kotlin.Pair b(java.lang.String token, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
            return s7.AbstractC3248u.a(java.lang.Long.valueOf(e().getLong(token, j9)), java.lang.Integer.valueOf(e().getInt("count#" + token, 0)));
        }

        @Override // S6.i.c
        public synchronized void c(java.lang.String token, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
            int i9 = e().getInt("count#" + token, -1) + 1;
            e().edit().putLong(token, j9).putInt("count#" + token, i9).apply();
        }

        @Override // S6.i.c
        public boolean d(java.lang.String token) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
            return e().contains(token);
        }
    }

    public interface c {
        void a(java.lang.String str);

        kotlin.Pair b(java.lang.String str, long j9);

        void c(java.lang.String str, long j9);

        boolean d(java.lang.String str);
    }

    public i(S6.i.c store, long j9, long j10, float f9, kotlin.jvm.functions.Function0 timeProvider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(store, "store");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.f4184a = store;
        this.f4185b = j9;
        this.f4186c = j10;
        this.f4187d = f9;
        this.f4188e = timeProvider;
    }

    private final long b(int i9) {
        long j9 = this.f4185b;
        for (int i10 = 0; i10 < i9; i10++) {
            j9 = (long) (j9 * this.f4187d);
        }
        return java.lang.Math.min(j9, this.f4186c);
    }

    private final long e() {
        return ((java.lang.Number) this.f4188e.invoke()).longValue();
    }

    public final void a(java.lang.String operationKey) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operationKey, "operationKey");
        this.f4184a.c(operationKey, e());
    }

    public final void c(java.lang.String operationKey) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operationKey, "operationKey");
        if (this.f4184a.d(operationKey)) {
            this.f4184a.a(operationKey);
        }
    }

    public final boolean d(java.lang.String operationKey) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operationKey, "operationKey");
        return f(operationKey) > 0;
    }

    public final long f(java.lang.String operationKey) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operationKey, "operationKey");
        if (!this.f4184a.d(operationKey)) {
            return 0L;
        }
        kotlin.Pair b9 = this.f4184a.b(operationKey, Long.MAX_VALUE);
        long longValue = ((java.lang.Number) b9.a()).longValue();
        int intValue = ((java.lang.Number) b9.b()).intValue();
        long e9 = e() - longValue;
        long b10 = b(intValue);
        if (e9 >= 0 && e9 < b10) {
            return b10 - e9;
        }
        return 0L;
    }

    public /* synthetic */ i(S6.i.c cVar, long j9, long j10, float f9, kotlin.jvm.functions.Function0 function0, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j9, (i9 & 4) != 0 ? j9 : j10, (i9 & 8) != 0 ? 1.5f : f9, (i9 & 16) != 0 ? S6.i.a.f4189b : function0);
    }
}
