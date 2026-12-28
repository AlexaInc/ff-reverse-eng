package m8;

/* renamed from: m8.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2958b implements m8.e {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f28911a;

    public C2958b(java.security.cert.X509Certificate... caCerts) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(caCerts, "caCerts");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.security.cert.X509Certificate x509Certificate : caCerts) {
            javax.security.auth.x500.X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(subjectX500Principal, "caCert.subjectX500Principal");
            java.lang.Object obj = linkedHashMap.get(subjectX500Principal);
            if (obj == null) {
                obj = new java.util.LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, obj);
            }
            ((java.util.Set) obj).add(x509Certificate);
        }
        this.f28911a = linkedHashMap;
    }

    @Override // m8.e
    public java.security.cert.X509Certificate a(java.security.cert.X509Certificate cert) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cert, "cert");
        java.util.Set set = (java.util.Set) this.f28911a.get(cert.getIssuerX500Principal());
        java.lang.Object obj = null;
        if (set == null) {
            return null;
        }
        java.util.Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            java.lang.Object next = it.next();
            try {
                cert.verify(((java.security.cert.X509Certificate) next).getPublicKey());
                obj = next;
                break;
            } catch (java.lang.Exception unused) {
            }
        }
        return (java.security.cert.X509Certificate) obj;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj != this) {
            return (obj instanceof m8.C2958b) && kotlin.jvm.internal.Intrinsics.a(((m8.C2958b) obj).f28911a, this.f28911a);
        }
        return true;
    }

    public int hashCode() {
        return this.f28911a.hashCode();
    }
}
