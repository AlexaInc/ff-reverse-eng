package P0;

/* renamed from: P0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0565d {

    /* renamed from: j, reason: collision with root package name */
    public static final P0.C0565d.a f3235j = new P0.C0565d.a(null);

    /* renamed from: k, reason: collision with root package name */
    public static final P0.C0565d f3236k = new P0.C0565d(null, false, false, false, 15, null);

    /* renamed from: a, reason: collision with root package name */
    private final P0.EnumC0582v f3237a;

    /* renamed from: b, reason: collision with root package name */
    private final Z0.x f3238b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f3239c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f3240d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f3241e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f3242f;

    /* renamed from: g, reason: collision with root package name */
    private final long f3243g;

    /* renamed from: h, reason: collision with root package name */
    private final long f3244h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.Set f3245i;

    /* renamed from: P0.d$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: P0.d$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final android.net.Uri f3246a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f3247b;

        public b(android.net.Uri uri, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
            this.f3246a = uri;
            this.f3247b = z9;
        }

        public final android.net.Uri a() {
            return this.f3246a;
        }

        public final boolean b() {
            return this.f3247b;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!kotlin.jvm.internal.Intrinsics.a(P0.C0565d.b.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            P0.C0565d.b bVar = (P0.C0565d.b) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.f3246a, bVar.f3246a) && this.f3247b == bVar.f3247b;
        }

        public int hashCode() {
            return (this.f3246a.hashCode() * 31) + P0.AbstractC0566e.a(this.f3247b);
        }
    }

    public /* synthetic */ C0565d(P0.EnumC0582v enumC0582v, boolean z9, boolean z10, boolean z11, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? P0.EnumC0582v.NOT_REQUIRED : enumC0582v, (i9 & 2) != 0 ? false : z9, (i9 & 4) != 0 ? false : z10, (i9 & 8) != 0 ? false : z11);
    }

    public final long a() {
        return this.f3244h;
    }

    public final long b() {
        return this.f3243g;
    }

    public final java.util.Set c() {
        return this.f3245i;
    }

    public final android.net.NetworkRequest d() {
        return this.f3238b.b();
    }

    public final Z0.x e() {
        return this.f3238b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.Intrinsics.a(P0.C0565d.class, obj.getClass())) {
            return false;
        }
        P0.C0565d c0565d = (P0.C0565d) obj;
        if (this.f3239c == c0565d.f3239c && this.f3240d == c0565d.f3240d && this.f3241e == c0565d.f3241e && this.f3242f == c0565d.f3242f && this.f3243g == c0565d.f3243g && this.f3244h == c0565d.f3244h && kotlin.jvm.internal.Intrinsics.a(d(), c0565d.d()) && this.f3237a == c0565d.f3237a) {
            return kotlin.jvm.internal.Intrinsics.a(this.f3245i, c0565d.f3245i);
        }
        return false;
    }

    public final P0.EnumC0582v f() {
        return this.f3237a;
    }

    public final boolean g() {
        return android.os.Build.VERSION.SDK_INT < 24 || !this.f3245i.isEmpty();
    }

    public final boolean h() {
        return this.f3241e;
    }

    public int hashCode() {
        int hashCode = ((((((((this.f3237a.hashCode() * 31) + (this.f3239c ? 1 : 0)) * 31) + (this.f3240d ? 1 : 0)) * 31) + (this.f3241e ? 1 : 0)) * 31) + (this.f3242f ? 1 : 0)) * 31;
        long j9 = this.f3243g;
        int i9 = (hashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f3244h;
        int hashCode2 = (((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f3245i.hashCode()) * 31;
        android.net.NetworkRequest d9 = d();
        return hashCode2 + (d9 != null ? d9.hashCode() : 0);
    }

    public final boolean i() {
        return this.f3239c;
    }

    public final boolean j() {
        return this.f3240d;
    }

    public final boolean k() {
        return this.f3242f;
    }

    public java.lang.String toString() {
        return "Constraints{requiredNetworkType=" + this.f3237a + ", requiresCharging=" + this.f3239c + ", requiresDeviceIdle=" + this.f3240d + ", requiresBatteryNotLow=" + this.f3241e + ", requiresStorageNotLow=" + this.f3242f + ", contentTriggerUpdateDelayMillis=" + this.f3243g + ", contentTriggerMaxDelayMillis=" + this.f3244h + ", contentUriTriggers=" + this.f3245i + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0565d(P0.EnumC0582v requiredNetworkType, boolean z9, boolean z10, boolean z11) {
        this(requiredNetworkType, z9, false, z10, z11);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0565d(P0.EnumC0582v requiredNetworkType, boolean z9, boolean z10, boolean z11, boolean z12) {
        this(requiredNetworkType, z9, z10, z11, z12, -1L, 0L, null, 192, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
    }

    public /* synthetic */ C0565d(P0.EnumC0582v enumC0582v, boolean z9, boolean z10, boolean z11, boolean z12, long j9, long j10, java.util.Set set, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? P0.EnumC0582v.NOT_REQUIRED : enumC0582v, (i9 & 2) != 0 ? false : z9, (i9 & 4) != 0 ? false : z10, (i9 & 8) != 0 ? false : z11, (i9 & 16) != 0 ? false : z12, (i9 & 32) != 0 ? -1L : j9, (i9 & 64) != 0 ? -1L : j10, (i9 & 128) != 0 ? kotlin.collections.L.e() : set);
    }

    public C0565d(P0.EnumC0582v requiredNetworkType, boolean z9, boolean z10, boolean z11, boolean z12, long j9, long j10, java.util.Set contentUriTriggers) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.f3238b = new Z0.x(null, 1, null);
        this.f3237a = requiredNetworkType;
        this.f3239c = z9;
        this.f3240d = z10;
        this.f3241e = z11;
        this.f3242f = z12;
        this.f3243g = j9;
        this.f3244h = j10;
        this.f3245i = contentUriTriggers;
    }

    public C0565d(Z0.x requiredNetworkRequestCompat, P0.EnumC0582v requiredNetworkType, boolean z9, boolean z10, boolean z11, boolean z12, long j9, long j10, java.util.Set contentUriTriggers) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requiredNetworkRequestCompat, "requiredNetworkRequestCompat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.f3238b = requiredNetworkRequestCompat;
        this.f3237a = requiredNetworkType;
        this.f3239c = z9;
        this.f3240d = z10;
        this.f3241e = z11;
        this.f3242f = z12;
        this.f3243g = j9;
        this.f3244h = j10;
        this.f3245i = contentUriTriggers;
    }

    public C0565d(P0.C0565d other) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        this.f3239c = other.f3239c;
        this.f3240d = other.f3240d;
        this.f3238b = other.f3238b;
        this.f3237a = other.f3237a;
        this.f3241e = other.f3241e;
        this.f3242f = other.f3242f;
        this.f3245i = other.f3245i;
        this.f3243g = other.f3243g;
        this.f3244h = other.f3244h;
    }
}
