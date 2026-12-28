package k8;

/* renamed from: k8.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2689c implements k8.m {

    /* renamed from: a, reason: collision with root package name */
    public static final k8.C2689c.a f27300a = new k8.C2689c.a(null);

    /* renamed from: k8.c$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k8.m a() {
            if (b()) {
                return new k8.C2689c();
            }
            return null;
        }

        public final boolean b() {
            return j8.m.f26125a.h() && android.os.Build.VERSION.SDK_INT >= 29;
        }

        private a() {
        }
    }

    @Override // k8.m
    public boolean a(javax.net.ssl.SSLSocket sslSocket) {
        boolean isSupportedSocket;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        isSupportedSocket = android.net.ssl.SSLSockets.isSupportedSocket(sslSocket);
        return isSupportedSocket;
    }

    @Override // k8.m
    public java.lang.String b(javax.net.ssl.SSLSocket sslSocket) {
        java.lang.String applicationProtocol;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        applicationProtocol = sslSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : kotlin.jvm.internal.Intrinsics.a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // k8.m
    public void c(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        try {
            android.net.ssl.SSLSockets.setUseSessionTickets(sslSocket, true);
            javax.net.ssl.SSLParameters sSLParameters = sslSocket.getSSLParameters();
            sSLParameters.setApplicationProtocols((java.lang.String[]) j8.m.f26125a.b(protocols).toArray(new java.lang.String[0]));
            sslSocket.setSSLParameters(sSLParameters);
        } catch (java.lang.IllegalArgumentException e9) {
            throw new java.io.IOException("Android internal error", e9);
        }
    }

    @Override // k8.m
    public boolean isSupported() {
        return f27300a.b();
    }
}
