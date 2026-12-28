package k8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l implements k8.m {

    /* renamed from: a, reason: collision with root package name */
    private final k8.l.a f27324a;

    /* renamed from: b, reason: collision with root package name */
    private k8.m f27325b;

    public interface a {
        boolean a(javax.net.ssl.SSLSocket sSLSocket);

        k8.m b(javax.net.ssl.SSLSocket sSLSocket);
    }

    public l(k8.l.a socketAdapterFactory) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socketAdapterFactory, "socketAdapterFactory");
        this.f27324a = socketAdapterFactory;
    }

    private final synchronized k8.m d(javax.net.ssl.SSLSocket sSLSocket) {
        try {
            if (this.f27325b == null && this.f27324a.a(sSLSocket)) {
                this.f27325b = this.f27324a.b(sSLSocket);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f27325b;
    }

    @Override // k8.m
    public boolean a(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.f27324a.a(sslSocket);
    }

    @Override // k8.m
    public java.lang.String b(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        k8.m d9 = d(sslSocket);
        if (d9 != null) {
            return d9.b(sslSocket);
        }
        return null;
    }

    @Override // k8.m
    public void c(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        k8.m d9 = d(sslSocket);
        if (d9 != null) {
            d9.c(sslSocket, str, protocols);
        }
    }

    @Override // k8.m
    public boolean isSupported() {
        return true;
    }
}
