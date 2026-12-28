package k8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class k implements k8.m {

    /* renamed from: a, reason: collision with root package name */
    public static final k8.k.b f27322a = new k8.k.b(null);

    /* renamed from: b, reason: collision with root package name */
    private static final k8.l.a f27323b = new k8.k.a();

    public static final class a implements k8.l.a {
        a() {
        }

        @Override // k8.l.a
        public boolean a(javax.net.ssl.SSLSocket sslSocket) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return j8.g.f26107e.c() && org.conscrypt.Conscrypt.isConscrypt(sslSocket);
        }

        @Override // k8.l.a
        public k8.m b(javax.net.ssl.SSLSocket sslSocket) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return new k8.k();
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k8.l.a a() {
            return k8.k.f27323b;
        }

        private b() {
        }
    }

    @Override // k8.m
    public boolean a(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return org.conscrypt.Conscrypt.isConscrypt(sslSocket);
    }

    @Override // k8.m
    public java.lang.String b(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (a(sslSocket)) {
            return org.conscrypt.Conscrypt.getApplicationProtocol(sslSocket);
        }
        return null;
    }

    @Override // k8.m
    public void c(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (a(sslSocket)) {
            org.conscrypt.Conscrypt.setUseSessionTickets(sslSocket, true);
            org.conscrypt.Conscrypt.setApplicationProtocols(sslSocket, (java.lang.String[]) j8.m.f26125a.b(protocols).toArray(new java.lang.String[0]));
        }
    }

    @Override // k8.m
    public boolean isSupported() {
        return j8.g.f26107e.c();
    }
}
