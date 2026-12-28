package com.google.android.play.core.integrity;

import android.os.Build;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class p extends IntegrityTokenRequest {

    /* renamed from: a, reason: collision with root package name */
    private final String f18206a;

    /* renamed from: b, reason: collision with root package name */
    private final Long f18207b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f18208c = null;

    /* synthetic */ p(String str, Long l5, Object obj, o oVar) {
        this.f18206a = str;
        this.f18207b = l5;
    }

    private static boolean c() {
        return Build.VERSION.SDK_INT >= 23;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long a() {
        return this.f18207b;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String b() {
        return this.f18206a;
    }

    public final boolean equals(Object obj) {
        boolean z5;
        Long l5;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (this.f18206a.equals(integrityTokenRequest.b()) && ((l5 = this.f18207b) != null ? l5.equals(integrityTokenRequest.a()) : integrityTokenRequest.a() == null)) {
                z5 = true;
                if ((obj instanceof p) || !c()) {
                    return z5;
                }
                p pVar = (p) obj;
                if (!z5) {
                    return false;
                }
                Object obj2 = pVar.f18208c;
                return true;
            }
        }
        z5 = false;
        if (obj instanceof p) {
        }
        return z5;
    }

    public final int hashCode() {
        int hashCode = this.f18206a.hashCode() ^ 1000003;
        Long l5 = this.f18207b;
        int hashCode2 = (hashCode * 1000003) ^ (l5 == null ? 0 : l5.hashCode());
        return c() ? hashCode2 * 1000003 : hashCode2;
    }

    public final String toString() {
        String str = "IntegrityTokenRequest{nonce=" + this.f18206a + ", cloudProjectNumber=" + this.f18207b;
        if (c()) {
            str = str.concat(", network=null");
        }
        return str.concat("}");
    }
}
