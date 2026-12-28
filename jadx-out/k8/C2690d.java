package k8;

/* renamed from: k8.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2690d extends m8.AbstractC2959c {

    /* renamed from: d, reason: collision with root package name */
    public static final k8.C2690d.a f27301d = new k8.C2690d.a(null);

    /* renamed from: b, reason: collision with root package name */
    private final javax.net.ssl.X509TrustManager f27302b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.http.X509TrustManagerExtensions f27303c;

    /* renamed from: k8.d$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k8.C2690d a(javax.net.ssl.X509TrustManager trustManager) {
            android.net.http.X509TrustManagerExtensions x509TrustManagerExtensions;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new android.net.http.X509TrustManagerExtensions(trustManager);
            } catch (java.lang.IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new k8.C2690d(trustManager, x509TrustManagerExtensions);
            }
            return null;
        }

        private a() {
        }
    }

    public C2690d(javax.net.ssl.X509TrustManager trustManager, android.net.http.X509TrustManagerExtensions x509TrustManagerExtensions) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f27302b = trustManager;
        this.f27303c = x509TrustManagerExtensions;
    }

    @Override // m8.AbstractC2959c
    public java.util.List a(java.util.List chain, java.lang.String hostname) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chain, "chain");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostname, "hostname");
        try {
            java.util.List<java.security.cert.X509Certificate> checkServerTrusted = this.f27303c.checkServerTrusted((java.security.cert.X509Certificate[]) chain.toArray(new java.security.cert.X509Certificate[0]), "RSA", hostname);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (java.security.cert.CertificateException e9) {
            javax.net.ssl.SSLPeerUnverifiedException sSLPeerUnverifiedException = new javax.net.ssl.SSLPeerUnverifiedException(e9.getMessage());
            sSLPeerUnverifiedException.initCause(e9);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof k8.C2690d) && ((k8.C2690d) obj).f27302b == this.f27302b;
    }

    public int hashCode() {
        return java.lang.System.identityHashCode(this.f27302b);
    }
}
