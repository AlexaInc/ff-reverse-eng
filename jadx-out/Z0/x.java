package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class x {

    /* renamed from: b, reason: collision with root package name */
    public static final Z0.x.a f5935b = new Z0.x.a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.String f5936c;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f5937a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.lang.String a() {
            return Z0.x.f5936c;
        }

        private a() {
        }
    }

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("NetworkRequestCompat");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"NetworkRequestCompat\")");
        f5936c = i9;
    }

    public x(java.lang.Object obj) {
        this.f5937a = obj;
    }

    public final android.net.NetworkRequest b() {
        return (android.net.NetworkRequest) this.f5937a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Z0.x) && kotlin.jvm.internal.Intrinsics.a(this.f5937a, ((Z0.x) obj).f5937a);
    }

    public int hashCode() {
        java.lang.Object obj = this.f5937a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public java.lang.String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f5937a + ')';
    }

    public /* synthetic */ x(java.lang.Object obj, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : obj);
    }
}
