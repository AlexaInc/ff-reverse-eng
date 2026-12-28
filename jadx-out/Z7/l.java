package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final Z7.l.b f6303e = new Z7.l.b(null);

    /* renamed from: f, reason: collision with root package name */
    private static final Z7.i[] f6304f;

    /* renamed from: g, reason: collision with root package name */
    private static final Z7.i[] f6305g;

    /* renamed from: h, reason: collision with root package name */
    public static final Z7.l f6306h;

    /* renamed from: i, reason: collision with root package name */
    public static final Z7.l f6307i;

    /* renamed from: j, reason: collision with root package name */
    public static final Z7.l f6308j;

    /* renamed from: k, reason: collision with root package name */
    public static final Z7.l f6309k;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f6310a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f6311b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String[] f6312c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String[] f6313d;

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    static {
        Z7.i iVar = Z7.i.f6274o1;
        Z7.i iVar2 = Z7.i.f6277p1;
        Z7.i iVar3 = Z7.i.f6280q1;
        Z7.i iVar4 = Z7.i.f6232a1;
        Z7.i iVar5 = Z7.i.f6244e1;
        Z7.i iVar6 = Z7.i.f6235b1;
        Z7.i iVar7 = Z7.i.f6247f1;
        Z7.i iVar8 = Z7.i.f6265l1;
        Z7.i iVar9 = Z7.i.f6262k1;
        Z7.i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9};
        f6304f = iVarArr;
        Z7.i[] iVarArr2 = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, Z7.i.f6202L0, Z7.i.f6204M0, Z7.i.f6258j0, Z7.i.f6261k0, Z7.i.f6193H, Z7.i.f6201L, Z7.i.f6263l};
        f6305g = iVarArr2;
        Z7.l.a b9 = new Z7.l.a(true).b((Z7.i[]) java.util.Arrays.copyOf(iVarArr, iVarArr.length));
        Z7.G g9 = Z7.G.TLS_1_3;
        Z7.G g10 = Z7.G.TLS_1_2;
        f6306h = b9.e(g9, g10).d(true).a();
        f6307i = new Z7.l.a(true).b((Z7.i[]) java.util.Arrays.copyOf(iVarArr2, iVarArr2.length)).e(g9, g10).d(true).a();
        f6308j = new Z7.l.a(true).b((Z7.i[]) java.util.Arrays.copyOf(iVarArr2, iVarArr2.length)).e(g9, g10, Z7.G.TLS_1_1, Z7.G.TLS_1_0).d(true).a();
        f6309k = new Z7.l.a(false).a();
    }

    public l(boolean z9, boolean z10, java.lang.String[] strArr, java.lang.String[] strArr2) {
        this.f6310a = z9;
        this.f6311b = z10;
        this.f6312c = strArr;
        this.f6313d = strArr2;
    }

    private final Z7.l g(javax.net.ssl.SSLSocket sSLSocket, boolean z9) {
        java.lang.String[] cipherSuitesIntersection;
        java.lang.String[] tlsVersionsIntersection;
        if (this.f6312c != null) {
            java.lang.String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = a8.d.E(enabledCipherSuites, this.f6312c, Z7.i.f6233b.c());
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f6313d != null) {
            java.lang.String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(enabledProtocols, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = a8.d.E(enabledProtocols, this.f6313d, u7.AbstractC3329a.d());
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        java.lang.String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(supportedCipherSuites, "supportedCipherSuites");
        int x9 = a8.d.x(supportedCipherSuites, "TLS_FALLBACK_SCSV", Z7.i.f6233b.c());
        if (z9 && x9 != -1) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
            java.lang.String str = supportedCipherSuites[x9];
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = a8.d.o(cipherSuitesIntersection, str);
        }
        Z7.l.a aVar = new Z7.l.a(this);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
        Z7.l.a c9 = aVar.c((java.lang.String[]) java.util.Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(tlsVersionsIntersection, "tlsVersionsIntersection");
        return c9.f((java.lang.String[]) java.util.Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length)).a();
    }

    public final void c(javax.net.ssl.SSLSocket sslSocket, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Z7.l g9 = g(sslSocket, z9);
        if (g9.i() != null) {
            sslSocket.setEnabledProtocols(g9.f6313d);
        }
        if (g9.d() != null) {
            sslSocket.setEnabledCipherSuites(g9.f6312c);
        }
    }

    public final java.util.List d() {
        java.lang.String[] strArr = this.f6312c;
        if (strArr == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(strArr.length);
        for (java.lang.String str : strArr) {
            arrayList.add(Z7.i.f6233b.b(str));
        }
        return kotlin.collections.CollectionsKt.m0(arrayList);
    }

    public final boolean e(javax.net.ssl.SSLSocket socket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socket, "socket");
        if (!this.f6310a) {
            return false;
        }
        java.lang.String[] strArr = this.f6313d;
        if (strArr != null && !a8.d.u(strArr, socket.getEnabledProtocols(), u7.AbstractC3329a.d())) {
            return false;
        }
        java.lang.String[] strArr2 = this.f6312c;
        return strArr2 == null || a8.d.u(strArr2, socket.getEnabledCipherSuites(), Z7.i.f6233b.c());
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Z7.l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z9 = this.f6310a;
        Z7.l lVar = (Z7.l) obj;
        if (z9 != lVar.f6310a) {
            return false;
        }
        return !z9 || (java.util.Arrays.equals(this.f6312c, lVar.f6312c) && java.util.Arrays.equals(this.f6313d, lVar.f6313d) && this.f6311b == lVar.f6311b);
    }

    public final boolean f() {
        return this.f6310a;
    }

    public final boolean h() {
        return this.f6311b;
    }

    public int hashCode() {
        if (!this.f6310a) {
            return 17;
        }
        java.lang.String[] strArr = this.f6312c;
        int hashCode = (527 + (strArr != null ? java.util.Arrays.hashCode(strArr) : 0)) * 31;
        java.lang.String[] strArr2 = this.f6313d;
        return ((hashCode + (strArr2 != null ? java.util.Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f6311b ? 1 : 0);
    }

    public final java.util.List i() {
        java.lang.String[] strArr = this.f6313d;
        if (strArr == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(strArr.length);
        for (java.lang.String str : strArr) {
            arrayList.add(Z7.G.f6090b.a(str));
        }
        return kotlin.collections.CollectionsKt.m0(arrayList);
    }

    public java.lang.String toString() {
        if (!this.f6310a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + j$.util.Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + j$.util.Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f6311b + ')';
    }

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f6314a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String[] f6315b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String[] f6316c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6317d;

        public a(boolean z9) {
            this.f6314a = z9;
        }

        public final Z7.l a() {
            return new Z7.l(this.f6314a, this.f6317d, this.f6315b, this.f6316c);
        }

        public final Z7.l.a b(Z7.i... cipherSuites) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (!this.f6314a) {
                throw new java.lang.IllegalArgumentException("no cipher suites for cleartext connections");
            }
            java.util.ArrayList arrayList = new java.util.ArrayList(cipherSuites.length);
            for (Z7.i iVar : cipherSuites) {
                arrayList.add(iVar.c());
            }
            java.lang.String[] strArr = (java.lang.String[]) arrayList.toArray(new java.lang.String[0]);
            return c((java.lang.String[]) java.util.Arrays.copyOf(strArr, strArr.length));
        }

        public final Z7.l.a c(java.lang.String... cipherSuites) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (!this.f6314a) {
                throw new java.lang.IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new java.lang.IllegalArgumentException("At least one cipher suite is required");
            }
            this.f6315b = (java.lang.String[]) cipherSuites.clone();
            return this;
        }

        public final Z7.l.a d(boolean z9) {
            if (!this.f6314a) {
                throw new java.lang.IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f6317d = z9;
            return this;
        }

        public final Z7.l.a e(Z7.G... tlsVersions) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (!this.f6314a) {
                throw new java.lang.IllegalArgumentException("no TLS versions for cleartext connections");
            }
            java.util.ArrayList arrayList = new java.util.ArrayList(tlsVersions.length);
            for (Z7.G g9 : tlsVersions) {
                arrayList.add(g9.b());
            }
            java.lang.String[] strArr = (java.lang.String[]) arrayList.toArray(new java.lang.String[0]);
            return f((java.lang.String[]) java.util.Arrays.copyOf(strArr, strArr.length));
        }

        public final Z7.l.a f(java.lang.String... tlsVersions) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (!this.f6314a) {
                throw new java.lang.IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new java.lang.IllegalArgumentException("At least one TLS version is required");
            }
            this.f6316c = (java.lang.String[]) tlsVersions.clone();
            return this;
        }

        public a(Z7.l connectionSpec) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectionSpec, "connectionSpec");
            this.f6314a = connectionSpec.f();
            this.f6315b = connectionSpec.f6312c;
            this.f6316c = connectionSpec.f6313d;
            this.f6317d = connectionSpec.h();
        }
    }
}
