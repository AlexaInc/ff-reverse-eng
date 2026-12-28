package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
final class p extends com.google.android.play.core.integrity.IntegrityTokenRequest {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f21289a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Long f21290b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f21291c = null;

    /* synthetic */ p(java.lang.String str, java.lang.Long l9, java.lang.Object obj, com.google.android.play.core.integrity.o oVar) {
        this.f21289a = str;
        this.f21290b = l9;
    }

    private static boolean c() {
        return android.os.Build.VERSION.SDK_INT >= 23;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final java.lang.Long a() {
        return this.f21290b;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final java.lang.String b() {
        return this.f21289a;
    }

    public final boolean equals(java.lang.Object obj) {
        boolean z9;
        java.lang.Long l9;
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.android.play.core.integrity.IntegrityTokenRequest) {
            com.google.android.play.core.integrity.IntegrityTokenRequest integrityTokenRequest = (com.google.android.play.core.integrity.IntegrityTokenRequest) obj;
            if (this.f21289a.equals(integrityTokenRequest.b()) && ((l9 = this.f21290b) != null ? l9.equals(integrityTokenRequest.a()) : integrityTokenRequest.a() == null)) {
                z9 = true;
                if ((obj instanceof com.google.android.play.core.integrity.p) || !c()) {
                    return z9;
                }
                com.google.android.play.core.integrity.p pVar = (com.google.android.play.core.integrity.p) obj;
                if (!z9) {
                    return false;
                }
                java.lang.Object obj2 = pVar.f21291c;
                return true;
            }
        }
        z9 = false;
        if (obj instanceof com.google.android.play.core.integrity.p) {
        }
        return z9;
    }

    public final int hashCode() {
        int hashCode = this.f21289a.hashCode() ^ 1000003;
        java.lang.Long l9 = this.f21290b;
        int hashCode2 = (hashCode * 1000003) ^ (l9 == null ? 0 : l9.hashCode());
        return c() ? hashCode2 * 1000003 : hashCode2;
    }

    public final java.lang.String toString() {
        java.lang.String str = "IntegrityTokenRequest{nonce=" + this.f21289a + ", cloudProjectNumber=" + this.f21290b;
        if (c()) {
            str = str.concat(", network=null");
        }
        return str.concat("}");
    }
}
