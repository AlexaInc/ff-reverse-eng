package j8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class f extends j8.m {

    /* renamed from: e, reason: collision with root package name */
    public static final j8.f.a f26104e;

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f26105f;

    /* renamed from: d, reason: collision with root package name */
    private final java.security.Provider f26106d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j8.f a() {
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            if (b()) {
                return new j8.f(defaultConstructorMarker);
            }
            return null;
        }

        public final boolean b() {
            return j8.f.f26105f;
        }

        private a() {
        }
    }

    static {
        j8.f.a aVar = new j8.f.a(null);
        f26104e = aVar;
        boolean z9 = false;
        try {
            java.lang.Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, aVar.getClass().getClassLoader());
            z9 = true;
        } catch (java.lang.ClassNotFoundException unused) {
        }
        f26105f = z9;
    }

    public /* synthetic */ f(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // j8.m
    public void e(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        super.e(sslSocket, str, protocols);
    }

    @Override // j8.m
    public java.lang.String h(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return super.h(sslSocket);
    }

    @Override // j8.m
    public javax.net.ssl.SSLContext n() {
        javax.net.ssl.SSLContext sSLContext = javax.net.ssl.SSLContext.getInstance("TLS", this.f26106d);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // j8.m
    public javax.net.ssl.X509TrustManager p() {
        javax.net.ssl.TrustManagerFactory trustManagerFactory = javax.net.ssl.TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        trustManagerFactory.init((java.security.KeyStore) null);
        javax.net.ssl.TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        kotlin.jvm.internal.Intrinsics.c(trustManagers);
        if (trustManagers.length == 1) {
            javax.net.ssl.TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof javax.net.ssl.X509TrustManager) {
                kotlin.jvm.internal.Intrinsics.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (javax.net.ssl.X509TrustManager) trustManager;
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Unexpected default trust managers: ");
        java.lang.String arrays = java.util.Arrays.toString(trustManagers);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(arrays, "toString(this)");
        sb.append(arrays);
        throw new java.lang.IllegalStateException(sb.toString().toString());
    }

    private f() {
        this.f26106d = new org.bouncycastle.jsse.provider.BouncyCastleJsseProvider();
    }
}
