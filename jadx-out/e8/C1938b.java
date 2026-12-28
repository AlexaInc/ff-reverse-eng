package e8;

/* renamed from: e8.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C1938b {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f23552a;

    /* renamed from: b, reason: collision with root package name */
    private int f23553b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f23554c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f23555d;

    public C1938b(java.util.List connectionSpecs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        this.f23552a = connectionSpecs;
    }

    private final boolean c(javax.net.ssl.SSLSocket sSLSocket) {
        int size = this.f23552a.size();
        for (int i9 = this.f23553b; i9 < size; i9++) {
            if (((Z7.l) this.f23552a.get(i9)).e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final Z7.l a(javax.net.ssl.SSLSocket sslSocket) {
        Z7.l lVar;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        int i9 = this.f23553b;
        int size = this.f23552a.size();
        while (true) {
            if (i9 >= size) {
                lVar = null;
                break;
            }
            lVar = (Z7.l) this.f23552a.get(i9);
            if (lVar.e(sslSocket)) {
                this.f23553b = i9 + 1;
                break;
            }
            i9++;
        }
        if (lVar != null) {
            this.f23554c = c(sslSocket);
            lVar.c(sslSocket, this.f23555d);
            return lVar;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f23555d);
        sb.append(", modes=");
        sb.append(this.f23552a);
        sb.append(", supported protocols=");
        java.lang.String[] enabledProtocols = sslSocket.getEnabledProtocols();
        kotlin.jvm.internal.Intrinsics.c(enabledProtocols);
        java.lang.String arrays = java.util.Arrays.toString(enabledProtocols);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(arrays, "toString(this)");
        sb.append(arrays);
        throw new java.net.UnknownServiceException(sb.toString());
    }

    public final boolean b(java.io.IOException e9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e9, "e");
        this.f23555d = true;
        if (!this.f23554c || (e9 instanceof java.net.ProtocolException) || (e9 instanceof java.io.InterruptedIOException)) {
            return false;
        }
        return (((e9 instanceof javax.net.ssl.SSLHandshakeException) && (e9.getCause() instanceof java.security.cert.CertificateException)) || (e9 instanceof javax.net.ssl.SSLPeerUnverifiedException) || !(e9 instanceof javax.net.ssl.SSLException)) ? false : true;
    }
}
