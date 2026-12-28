package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum A {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    /* renamed from: b, reason: collision with root package name */
    public static final Z7.A.a f6022b = new Z7.A.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f6030a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Z7.A a(java.lang.String protocol) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocol, "protocol");
            Z7.A a9 = Z7.A.HTTP_1_0;
            if (kotlin.jvm.internal.Intrinsics.a(protocol, a9.f6030a)) {
                return a9;
            }
            Z7.A a10 = Z7.A.HTTP_1_1;
            if (kotlin.jvm.internal.Intrinsics.a(protocol, a10.f6030a)) {
                return a10;
            }
            Z7.A a11 = Z7.A.H2_PRIOR_KNOWLEDGE;
            if (kotlin.jvm.internal.Intrinsics.a(protocol, a11.f6030a)) {
                return a11;
            }
            Z7.A a12 = Z7.A.HTTP_2;
            if (kotlin.jvm.internal.Intrinsics.a(protocol, a12.f6030a)) {
                return a12;
            }
            Z7.A a13 = Z7.A.SPDY_3;
            if (kotlin.jvm.internal.Intrinsics.a(protocol, a13.f6030a)) {
                return a13;
            }
            Z7.A a14 = Z7.A.QUIC;
            if (kotlin.jvm.internal.Intrinsics.a(protocol, a14.f6030a)) {
                return a14;
            }
            throw new java.io.IOException("Unexpected protocol: " + protocol);
        }

        private a() {
        }
    }

    A(java.lang.String str) {
        this.f6030a = str;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.f6030a;
    }
}
