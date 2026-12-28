package j8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l extends j8.m {

    /* renamed from: e, reason: collision with root package name */
    public static final j8.l.a f26122e;

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f26123f;

    /* renamed from: d, reason: collision with root package name */
    private final java.security.Provider f26124d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j8.l a() {
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            if (b()) {
                return new j8.l(defaultConstructorMarker);
            }
            return null;
        }

        public final boolean b() {
            return j8.l.f26123f;
        }

        private a() {
        }
    }

    static {
        j8.l.a aVar = new j8.l.a(null);
        f26122e = aVar;
        boolean z9 = false;
        try {
            java.lang.Class.forName("org.openjsse.net.ssl.OpenJSSE", false, aVar.getClass().getClassLoader());
            z9 = true;
        } catch (java.lang.ClassNotFoundException unused) {
        }
        f26123f = z9;
    }

    public /* synthetic */ l(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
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
        javax.net.ssl.SSLContext sSLContext = javax.net.ssl.SSLContext.getInstance("TLSv1.3", this.f26124d);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sSLContext, "getInstance(\"TLSv1.3\", provider)");
        return sSLContext;
    }

    @Override // j8.m
    public javax.net.ssl.X509TrustManager p() {
        javax.net.ssl.TrustManagerFactory trustManagerFactory = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm(), this.f26124d);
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

    private l() {
        this.f26124d = new org.openjsse.net.ssl.OpenJSSE();
    }
}
