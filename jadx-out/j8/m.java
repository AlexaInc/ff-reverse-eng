package j8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public static final j8.m.a f26125a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile j8.m f26126b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.logging.Logger f26127c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final j8.m d() {
            k8.C2691e.f27304a.b();
            j8.m a9 = j8.C2371c.f26095e.a();
            if (a9 != null) {
                return a9;
            }
            j8.m a10 = j8.C2373e.f26098f.a();
            kotlin.jvm.internal.Intrinsics.c(a10);
            return a10;
        }

        private final j8.m e() {
            j8.l a9;
            j8.f a10;
            j8.g b9;
            if (j() && (b9 = j8.g.f26107e.b()) != null) {
                return b9;
            }
            if (i() && (a10 = j8.f.f26104e.a()) != null) {
                return a10;
            }
            if (k() && (a9 = j8.l.f26122e.a()) != null) {
                return a9;
            }
            j8.k a11 = j8.k.f26120d.a();
            if (a11 != null) {
                return a11;
            }
            j8.m a12 = j8.h.f26111i.a();
            return a12 != null ? a12 : new j8.m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final j8.m f() {
            return h() ? d() : e();
        }

        private final boolean i() {
            return kotlin.jvm.internal.Intrinsics.a("BC", java.security.Security.getProviders()[0].getName());
        }

        private final boolean j() {
            return kotlin.jvm.internal.Intrinsics.a("Conscrypt", java.security.Security.getProviders()[0].getName());
        }

        private final boolean k() {
            return kotlin.jvm.internal.Intrinsics.a("OpenJSSE", java.security.Security.getProviders()[0].getName());
        }

        public final java.util.List b(java.util.List protocols) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : protocols) {
                if (((Z7.A) obj) != Z7.A.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(arrayList, 10));
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj2 = arrayList.get(i9);
                i9++;
                arrayList2.add(((Z7.A) obj2).toString());
            }
            return arrayList2;
        }

        public final byte[] c(java.util.List protocols) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
            o8.C3065e c3065e = new o8.C3065e();
            for (java.lang.String str : b(protocols)) {
                c3065e.n0(str.length());
                c3065e.O0(str);
            }
            return c3065e.h0();
        }

        public final j8.m g() {
            return j8.m.f26126b;
        }

        public final boolean h() {
            return kotlin.jvm.internal.Intrinsics.a("Dalvik", java.lang.System.getProperty("java.vm.name"));
        }

        private a() {
        }
    }

    static {
        j8.m.a aVar = new j8.m.a(null);
        f26125a = aVar;
        f26126b = aVar.f();
        f26127c = java.util.logging.Logger.getLogger(Z7.z.class.getName());
    }

    public static /* synthetic */ void l(j8.m mVar, java.lang.String str, int i9, java.lang.Throwable th, int i10, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i10 & 2) != 0) {
            i9 = 4;
        }
        if ((i10 & 4) != 0) {
            th = null;
        }
        mVar.k(str, i9, th);
    }

    public void b(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
    }

    public m8.AbstractC2959c c(javax.net.ssl.X509TrustManager trustManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        return new m8.C2957a(d(trustManager));
    }

    public m8.e d(javax.net.ssl.X509TrustManager trustManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        java.security.cert.X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "trustManager.acceptedIssuers");
        return new m8.C2958b((java.security.cert.X509Certificate[]) java.util.Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
    }

    public void f(java.net.Socket socket, java.net.InetSocketAddress address, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socket, "socket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
        socket.connect(address, i9);
    }

    public final java.lang.String g() {
        return "OkHttp";
    }

    public java.lang.String h(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return null;
    }

    public java.lang.Object i(java.lang.String closer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(closer, "closer");
        if (f26127c.isLoggable(java.util.logging.Level.FINE)) {
            return new java.lang.Throwable(closer);
        }
        return null;
    }

    public boolean j(java.lang.String hostname) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostname, "hostname");
        return true;
    }

    public void k(java.lang.String message, int i9, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        f26127c.log(i9 == 5 ? java.util.logging.Level.WARNING : java.util.logging.Level.INFO, message, th);
    }

    public void m(java.lang.String message, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        if (obj == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        k(message, 5, (java.lang.Throwable) obj);
    }

    public javax.net.ssl.SSLContext n() {
        javax.net.ssl.SSLContext sSLContext = javax.net.ssl.SSLContext.getInstance("TLS");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public javax.net.ssl.SSLSocketFactory o(javax.net.ssl.X509TrustManager trustManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        try {
            javax.net.ssl.SSLContext n9 = n();
            n9.init(null, new javax.net.ssl.TrustManager[]{trustManager}, null);
            javax.net.ssl.SSLSocketFactory socketFactory = n9.getSocketFactory();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (java.security.GeneralSecurityException e9) {
            throw new java.lang.AssertionError("No System TLS: " + e9, e9);
        }
    }

    public javax.net.ssl.X509TrustManager p() {
        javax.net.ssl.TrustManagerFactory trustManagerFactory = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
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

    public java.lang.String toString() {
        java.lang.String simpleName = getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
