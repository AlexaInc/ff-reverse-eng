package j8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class k extends j8.m {

    /* renamed from: d, reason: collision with root package name */
    public static final j8.k.a f26120d = new j8.k.a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f26121e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j8.k a() {
            if (b()) {
                return new j8.k();
            }
            return null;
        }

        public final boolean b() {
            return j8.k.f26121e;
        }

        private a() {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0020, code lost:
    
        if (r0.intValue() >= 9) goto L10;
     */
    static {
        /*
            j8.k$a r0 = new j8.k$a
            r1 = 0
            r0.<init>(r1)
            j8.k.f26120d = r0
            java.lang.String r0 = "java.specification.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            if (r0 == 0) goto L15
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            goto L16
        L15:
            r0 = r1
        L16:
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L24
            int r0 = r0.intValue()
            r1 = 9
            if (r0 < r1) goto L2c
        L22:
            r2 = 1
            goto L2c
        L24:
            java.lang.Class<javax.net.ssl.SSLSocket> r0 = javax.net.ssl.SSLSocket.class
            java.lang.String r4 = "getApplicationProtocol"
            r0.getMethod(r4, r1)     // Catch: java.lang.NoSuchMethodException -> L2c
            goto L22
        L2c:
            j8.k.f26121e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j8.k.<clinit>():void");
    }

    @Override // j8.m
    public void e(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        javax.net.ssl.SSLParameters sSLParameters = sslSocket.getSSLParameters();
        sSLParameters.setApplicationProtocols((java.lang.String[]) j8.m.f26125a.b(protocols).toArray(new java.lang.String[0]));
        sslSocket.setSSLParameters(sSLParameters);
    }

    @Override // j8.m
    public java.lang.String h(javax.net.ssl.SSLSocket sslSocket) {
        java.lang.String applicationProtocol;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        try {
            applicationProtocol = sslSocket.getApplicationProtocol();
            if (applicationProtocol == null ? true : kotlin.jvm.internal.Intrinsics.a(applicationProtocol, "")) {
                return null;
            }
            return applicationProtocol;
        } catch (java.lang.UnsupportedOperationException unused) {
            return null;
        }
    }
}
