package k8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i implements k8.m {

    /* renamed from: a, reason: collision with root package name */
    public static final k8.i.b f27316a = new k8.i.b(null);

    /* renamed from: b, reason: collision with root package name */
    private static final k8.l.a f27317b = new k8.i.a();

    public static final class a implements k8.l.a {
        a() {
        }

        @Override // k8.l.a
        public boolean a(javax.net.ssl.SSLSocket sslSocket) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            j8.f.f26104e.b();
            return false;
        }

        @Override // k8.l.a
        public k8.m b(javax.net.ssl.SSLSocket sslSocket) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return new k8.i();
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k8.l.a a() {
            return k8.i.f27317b;
        }

        private b() {
        }
    }

    @Override // k8.m
    public boolean a(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return false;
    }

    @Override // k8.m
    public java.lang.String b(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        java.lang.String applicationProtocol = ((org.bouncycastle.jsse.BCSSLSocket) sslSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : kotlin.jvm.internal.Intrinsics.a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // k8.m
    public void c(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (a(sslSocket)) {
            org.bouncycastle.jsse.BCSSLSocket bCSSLSocket = (org.bouncycastle.jsse.BCSSLSocket) sslSocket;
            org.bouncycastle.jsse.BCSSLParameters parameters = bCSSLSocket.getParameters();
            parameters.setApplicationProtocols((java.lang.String[]) j8.m.f26125a.b(protocols).toArray(new java.lang.String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }

    @Override // k8.m
    public boolean isSupported() {
        return j8.f.f26104e.b();
    }
}
