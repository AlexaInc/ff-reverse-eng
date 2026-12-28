package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class ApiMetadata extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.api.ApiMetadata> CREATOR = com.google.android.gms.common.api.d.a();

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.android.gms.common.api.ApiMetadata f15765d = J2().a();

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.ApiMetadata f15766e;

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.ComplianceOptions f15767a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15768b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15769c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private com.google.android.gms.common.api.ComplianceOptions f15770a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f15771b = false;

        /* renamed from: c, reason: collision with root package name */
        private boolean f15772c;

        public com.google.android.gms.common.api.ApiMetadata a() {
            com.google.android.gms.common.api.ApiMetadata apiMetadata = new com.google.android.gms.common.api.ApiMetadata(this.f15770a, this.f15771b);
            apiMetadata.K2(this.f15772c);
            return apiMetadata;
        }

        final /* synthetic */ com.google.android.gms.common.api.ApiMetadata.a b(boolean z9) {
            this.f15772c = z9;
            return this;
        }
    }

    static {
        com.google.android.gms.common.api.ApiMetadata.a J22 = J2();
        J22.b(true);
        f15766e = J22.a();
    }

    ApiMetadata(com.google.android.gms.common.api.ComplianceOptions complianceOptions, boolean z9) {
        this.f15767a = complianceOptions;
        this.f15768b = z9;
    }

    public static final com.google.android.gms.common.api.ApiMetadata I2() {
        return f15765d;
    }

    public static com.google.android.gms.common.api.ApiMetadata.a J2() {
        return new com.google.android.gms.common.api.ApiMetadata.a();
    }

    final /* synthetic */ void K2(boolean z9) {
        this.f15769c = z9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.common.api.ApiMetadata)) {
            return false;
        }
        com.google.android.gms.common.api.ApiMetadata apiMetadata = (com.google.android.gms.common.api.ApiMetadata) obj;
        return z3.AbstractC3517i.a(this.f15767a, apiMetadata.f15767a) && this.f15769c == apiMetadata.f15769c && this.f15768b == apiMetadata.f15768b;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f15767a, java.lang.Boolean.valueOf(this.f15769c), java.lang.Boolean.valueOf(this.f15768b));
    }

    public final java.lang.String toString() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f15767a);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 31);
        sb.append("ApiMetadata(complianceOptions=");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        if (this.f15769c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f15767a, i9, false);
        A3.b.c(parcel, 2, this.f15768b);
        A3.b.b(parcel, a9);
    }
}
