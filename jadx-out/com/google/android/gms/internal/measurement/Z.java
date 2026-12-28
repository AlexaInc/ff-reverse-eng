package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Z extends com.google.android.gms.internal.measurement.AbstractC1320g0 {

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f17644c;

    /* renamed from: d, reason: collision with root package name */
    private final int f17645d;

    /* renamed from: e, reason: collision with root package name */
    private final int f17646e;

    /* synthetic */ Z(java.lang.String str, boolean z9, int i9, com.google.android.gms.internal.measurement.V v9, com.google.android.gms.internal.measurement.W w9, int i10, com.google.android.gms.internal.measurement.Y y9) {
        this.f17644c = str;
        this.f17645d = i9;
        this.f17646e = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1320g0
    public final com.google.android.gms.internal.measurement.V a() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1320g0
    public final com.google.android.gms.internal.measurement.W b() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1320g0
    public final java.lang.String c() {
        return this.f17644c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1320g0
    public final boolean d() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1320g0
    public final int e() {
        return this.f17645d;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.android.gms.internal.measurement.AbstractC1320g0) {
            com.google.android.gms.internal.measurement.AbstractC1320g0 abstractC1320g0 = (com.google.android.gms.internal.measurement.AbstractC1320g0) obj;
            if (this.f17644c.equals(abstractC1320g0.c())) {
                abstractC1320g0.d();
                int i9 = this.f17645d;
                int e9 = abstractC1320g0.e();
                if (i9 == 0) {
                    throw null;
                }
                if (i9 == e9) {
                    abstractC1320g0.a();
                    abstractC1320g0.b();
                    int i10 = this.f17646e;
                    int f9 = abstractC1320g0.f();
                    if (i10 == 0) {
                        throw null;
                    }
                    if (f9 == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1320g0
    public final int f() {
        return this.f17646e;
    }

    public final int hashCode() {
        int hashCode = this.f17644c.hashCode() ^ 1000003;
        int i9 = this.f17645d;
        if (i9 == 0) {
            throw null;
        }
        int i10 = (((hashCode * 1000003) ^ 1237) * 1000003) ^ i9;
        if (this.f17646e != 0) {
            return (i10 * 583896283) ^ 1;
        }
        throw null;
    }

    public final java.lang.String toString() {
        int i9 = this.f17645d;
        java.lang.String str = i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "null" : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        java.lang.String str2 = this.f17646e == 1 ? "READ_AND_WRITE" : "null";
        return "FileComplianceOptions{fileOwner=" + this.f17644c + ", hasDifferentDmaOwner=false, fileChecks=" + str + ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=" + str2 + "}";
    }
}
