package m8;

/* renamed from: m8.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2957a extends m8.AbstractC2959c {

    /* renamed from: c, reason: collision with root package name */
    public static final m8.C2957a.C0356a f28909c = new m8.C2957a.C0356a(null);

    /* renamed from: b, reason: collision with root package name */
    private final m8.e f28910b;

    /* renamed from: m8.a$a, reason: collision with other inner class name */
    public static final class C0356a {
        public /* synthetic */ C0356a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0356a() {
        }
    }

    public C2957a(m8.e trustRootIndex) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trustRootIndex, "trustRootIndex");
        this.f28910b = trustRootIndex;
    }

    private final boolean b(java.security.cert.X509Certificate x509Certificate, java.security.cert.X509Certificate x509Certificate2) {
        if (!kotlin.jvm.internal.Intrinsics.a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (java.security.GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // m8.AbstractC2959c
    public java.util.List a(java.util.List chain, java.lang.String hostname) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chain, "chain");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostname, "hostname");
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque(chain);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.Object removeFirst = arrayDeque.removeFirst();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(removeFirst, "queue.removeFirst()");
        arrayList.add(removeFirst);
        boolean z9 = false;
        for (int i9 = 0; i9 < 9; i9++) {
            java.lang.Object obj = arrayList.get(arrayList.size() - 1);
            kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            java.security.cert.X509Certificate x509Certificate = (java.security.cert.X509Certificate) obj;
            java.security.cert.X509Certificate a9 = this.f28910b.a(x509Certificate);
            if (a9 == null) {
                java.util.Iterator it = arrayDeque.iterator();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it, "queue.iterator()");
                while (it.hasNext()) {
                    java.lang.Object next = it.next();
                    kotlin.jvm.internal.Intrinsics.d(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    java.security.cert.X509Certificate x509Certificate2 = (java.security.cert.X509Certificate) next;
                    if (b(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (!z9) {
                    throw new javax.net.ssl.SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                }
                return arrayList;
            }
            if (arrayList.size() > 1 || !kotlin.jvm.internal.Intrinsics.a(x509Certificate, a9)) {
                arrayList.add(a9);
            }
            if (b(a9, a9)) {
                return arrayList;
            }
            z9 = true;
        }
        throw new javax.net.ssl.SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof m8.C2957a) && kotlin.jvm.internal.Intrinsics.a(((m8.C2957a) obj).f28910b, this.f28910b);
    }

    public int hashCode() {
        return this.f28910b.hashCode();
    }
}
