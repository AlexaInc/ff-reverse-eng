package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Z extends AbstractC0960g0 {

    /* renamed from: c, reason: collision with root package name */
    private final String f14561c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14562d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14563e;

    /* synthetic */ Z(String str, boolean z5, int i5, V v5, W w5, int i6, Y y5) {
        this.f14561c = str;
        this.f14562d = i5;
        this.f14563e = i6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0960g0
    public final V a() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0960g0
    public final W b() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0960g0
    public final String c() {
        return this.f14561c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0960g0
    public final boolean d() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0960g0
    public final int e() {
        return this.f14562d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0960g0) {
            AbstractC0960g0 abstractC0960g0 = (AbstractC0960g0) obj;
            if (this.f14561c.equals(abstractC0960g0.c())) {
                abstractC0960g0.d();
                int i5 = this.f14562d;
                int e5 = abstractC0960g0.e();
                if (i5 == 0) {
                    throw null;
                }
                if (i5 == e5) {
                    abstractC0960g0.a();
                    abstractC0960g0.b();
                    int i6 = this.f14563e;
                    int f5 = abstractC0960g0.f();
                    if (i6 == 0) {
                        throw null;
                    }
                    if (f5 == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0960g0
    public final int f() {
        return this.f14563e;
    }

    public final int hashCode() {
        int hashCode = this.f14561c.hashCode() ^ 1000003;
        int i5 = this.f14562d;
        if (i5 == 0) {
            throw null;
        }
        int i6 = (((hashCode * 1000003) ^ 1237) * 1000003) ^ i5;
        if (this.f14563e != 0) {
            return (i6 * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        int i5 = this.f14562d;
        String str = i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "null" : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        String str2 = this.f14563e == 1 ? "READ_AND_WRITE" : "null";
        return "FileComplianceOptions{fileOwner=" + this.f14561c + ", hasDifferentDmaOwner=false, fileChecks=" + str + ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=" + str2 + "}";
    }
}
