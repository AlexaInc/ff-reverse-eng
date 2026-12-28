package j8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g extends j8.m {

    /* renamed from: e, reason: collision with root package name */
    public static final j8.g.a f26107e;

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f26108f;

    /* renamed from: d, reason: collision with root package name */
    private final java.security.Provider f26109d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(int i9, int i10, int i11) {
            org.conscrypt.Conscrypt.Version version = org.conscrypt.Conscrypt.version();
            return version.major() != i9 ? version.major() > i9 : version.minor() != i10 ? version.minor() > i10 : version.patch() >= i11;
        }

        public final j8.g b() {
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            if (c()) {
                return new j8.g(defaultConstructorMarker);
            }
            return null;
        }

        public final boolean c() {
            return j8.g.f26108f;
        }

        private a() {
        }
    }

    public static final class b implements org.conscrypt.ConscryptHostnameVerifier {

        /* renamed from: a, reason: collision with root package name */
        public static final j8.g.b f26110a = new j8.g.b();

        private b() {
        }
    }

    static {
        j8.g.a aVar = new j8.g.a(null);
        f26107e = aVar;
        boolean z9 = false;
        try {
            java.lang.Class.forName("org.conscrypt.Conscrypt$Version", false, aVar.getClass().getClassLoader());
            if (org.conscrypt.Conscrypt.isAvailable()) {
                if (aVar.a(2, 1, 0)) {
                    z9 = true;
                }
            }
        } catch (java.lang.ClassNotFoundException | java.lang.NoClassDefFoundError unused) {
        }
        f26108f = z9;
    }

    public /* synthetic */ g(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // j8.m
    public void e(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (!org.conscrypt.Conscrypt.isConscrypt(sslSocket)) {
            super.e(sslSocket, str, protocols);
        } else {
            org.conscrypt.Conscrypt.setUseSessionTickets(sslSocket, true);
            org.conscrypt.Conscrypt.setApplicationProtocols(sslSocket, (java.lang.String[]) j8.m.f26125a.b(protocols).toArray(new java.lang.String[0]));
        }
    }

    @Override // j8.m
    public java.lang.String h(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return org.conscrypt.Conscrypt.isConscrypt(sslSocket) ? org.conscrypt.Conscrypt.getApplicationProtocol(sslSocket) : super.h(sslSocket);
    }

    @Override // j8.m
    public javax.net.ssl.SSLContext n() {
        javax.net.ssl.SSLContext sSLContext = javax.net.ssl.SSLContext.getInstance("TLS", this.f26109d);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // j8.m
    public javax.net.ssl.SSLSocketFactory o(javax.net.ssl.X509TrustManager trustManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        javax.net.ssl.SSLContext n9 = n();
        n9.init(null, new javax.net.ssl.TrustManager[]{trustManager}, null);
        javax.net.ssl.SSLSocketFactory socketFactory = n9.getSocketFactory();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // j8.m
    public javax.net.ssl.X509TrustManager p() {
        javax.net.ssl.TrustManagerFactory trustManagerFactory = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((java.security.KeyStore) null);
        javax.net.ssl.TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        kotlin.jvm.internal.Intrinsics.c(trustManagers);
        if (trustManagers.length == 1) {
            javax.net.ssl.TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof javax.net.ssl.X509TrustManager) {
                kotlin.jvm.internal.Intrinsics.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                javax.net.ssl.X509TrustManager x509TrustManager = (javax.net.ssl.X509TrustManager) trustManager;
                org.conscrypt.Conscrypt.setHostnameVerifier(x509TrustManager, j8.g.b.f26110a);
                return x509TrustManager;
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Unexpected default trust managers: ");
        java.lang.String arrays = java.util.Arrays.toString(trustManagers);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(arrays, "toString(this)");
        sb.append(arrays);
        throw new java.lang.IllegalStateException(sb.toString().toString());
    }

    private g() {
        java.security.Provider newProvider = org.conscrypt.Conscrypt.newProvider();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newProvider, "newProvider()");
        this.f26109d = newProvider;
    }
}
