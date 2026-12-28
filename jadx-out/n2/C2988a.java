package n2;

/* renamed from: n2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2988a {

    /* renamed from: d, reason: collision with root package name */
    public static final n2.C2988a.C0357a f29470d = new n2.C2988a.C0357a(null);

    /* renamed from: e, reason: collision with root package name */
    private static n2.C2988a f29471e;

    /* renamed from: a, reason: collision with root package name */
    private int f29472a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.UUID f29473b;

    /* renamed from: c, reason: collision with root package name */
    private android.content.Intent f29474c;

    /* renamed from: n2.a$a, reason: collision with other inner class name */
    public static final class C0357a {
        public /* synthetic */ C0357a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized boolean d(n2.C2988a c2988a) {
            n2.C2988a c9;
            c9 = c();
            n2.C2988a.f29471e = c2988a;
            return c9 != null;
        }

        public final synchronized n2.C2988a b(java.util.UUID callId, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
            n2.C2988a c9 = c();
            if (c9 != null && kotlin.jvm.internal.Intrinsics.a(c9.c(), callId) && c9.d() == i9) {
                d(null);
                return c9;
            }
            return null;
        }

        public final n2.C2988a c() {
            return n2.C2988a.f29471e;
        }

        private C0357a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2988a(int i9) {
        this(i9, null, 2, 0 == true ? 1 : 0);
    }

    public final java.util.UUID c() {
        return this.f29473b;
    }

    public final int d() {
        return this.f29472a;
    }

    public final android.content.Intent e() {
        return this.f29474c;
    }

    public final boolean f() {
        return f29470d.d(this);
    }

    public final void g(android.content.Intent intent) {
        this.f29474c = intent;
    }

    public C2988a(int i9, java.util.UUID callId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
        this.f29472a = i9;
        this.f29473b = callId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C2988a(int r1, java.util.UUID r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
        /*
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r3 = "randomUUID(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
        Ld:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.C2988a.<init>(int, java.util.UUID, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
