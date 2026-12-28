package S1;

/* renamed from: S1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0614a implements java.io.Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final S1.C0614a.C0077a f4066c = new S1.C0614a.C0077a(null);
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4067a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f4068b;

    /* renamed from: S1.a$a, reason: collision with other inner class name */
    public static final class C0077a {
        public /* synthetic */ C0077a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0077a() {
        }
    }

    /* renamed from: S1.a$b */
    public static final class b implements java.io.Serializable {

        /* renamed from: c, reason: collision with root package name */
        public static final S1.C0614a.b.C0078a f4069c = new S1.C0614a.b.C0078a(null);
        private static final long serialVersionUID = -2488473066578201069L;

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f4070a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f4071b;

        /* renamed from: S1.a$b$a, reason: collision with other inner class name */
        public static final class C0078a {
            public /* synthetic */ C0078a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0078a() {
            }
        }

        public b(java.lang.String str, java.lang.String appId) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appId, "appId");
            this.f4070a = str;
            this.f4071b = appId;
        }

        private final java.lang.Object readResolve() throws java.io.ObjectStreamException {
            return new S1.C0614a(this.f4070a, this.f4071b);
        }
    }

    public C0614a(java.lang.String str, java.lang.String applicationId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        this.f4067a = applicationId;
        this.f4068b = n2.W.d0(str) ? null : str;
    }

    private final java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return new S1.C0614a.b(this.f4068b, this.f4067a);
    }

    public final java.lang.String a() {
        return this.f4068b;
    }

    public final java.lang.String b() {
        return this.f4067a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof S1.C0614a)) {
            return false;
        }
        S1.C0614a c0614a = (S1.C0614a) obj;
        return n2.W.e(c0614a.f4068b, this.f4068b) && n2.W.e(c0614a.f4067a, this.f4067a);
    }

    public int hashCode() {
        java.lang.String str = this.f4068b;
        return (str != null ? str.hashCode() : 0) ^ this.f4067a.hashCode();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0614a(com.facebook.AccessToken accessToken) {
        this(accessToken.z(), com.facebook.e.m());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
    }
}
