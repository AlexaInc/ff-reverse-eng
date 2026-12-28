package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class ComplianceOptions extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.api.ComplianceOptions> CREATOR;

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.ComplianceOptions f15773e;

    /* renamed from: a, reason: collision with root package name */
    private final int f15774a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15775b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15776c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f15777d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private int f15778a = -1;

        /* renamed from: b, reason: collision with root package name */
        private int f15779b = -1;

        /* renamed from: c, reason: collision with root package name */
        private int f15780c = 0;

        /* renamed from: d, reason: collision with root package name */
        private boolean f15781d = true;

        public com.google.android.gms.common.api.ComplianceOptions a() {
            return new com.google.android.gms.common.api.ComplianceOptions(this.f15778a, this.f15779b, this.f15780c, this.f15781d);
        }

        public com.google.android.gms.common.api.ComplianceOptions.a b(int i9) {
            this.f15778a = i9;
            return this;
        }

        public com.google.android.gms.common.api.ComplianceOptions.a c(int i9) {
            this.f15779b = i9;
            return this;
        }

        public com.google.android.gms.common.api.ComplianceOptions.a d(boolean z9) {
            this.f15781d = z9;
            return this;
        }

        public com.google.android.gms.common.api.ComplianceOptions.a e(int i9) {
            this.f15780c = i9;
            return this;
        }
    }

    static {
        com.google.android.gms.common.api.ComplianceOptions.a I22 = I2();
        I22.b(-1);
        I22.c(-1);
        I22.e(0);
        I22.d(true);
        f15773e = I22.a();
        CREATOR = new com.google.android.gms.common.api.f();
    }

    ComplianceOptions(int i9, int i10, int i11, boolean z9) {
        this.f15774a = i9;
        this.f15775b = i10;
        this.f15776c = i11;
        this.f15777d = z9;
    }

    public static com.google.android.gms.common.api.ComplianceOptions.a I2() {
        return new com.google.android.gms.common.api.ComplianceOptions.a();
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.common.api.ComplianceOptions)) {
            return false;
        }
        com.google.android.gms.common.api.ComplianceOptions complianceOptions = (com.google.android.gms.common.api.ComplianceOptions) obj;
        return this.f15774a == complianceOptions.f15774a && this.f15775b == complianceOptions.f15775b && this.f15776c == complianceOptions.f15776c && this.f15777d == complianceOptions.f15777d;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f15774a), java.lang.Integer.valueOf(this.f15775b), java.lang.Integer.valueOf(this.f15776c), java.lang.Boolean.valueOf(this.f15777d));
    }

    public final java.lang.String toString() {
        int i9 = this.f15774a;
        int length = java.lang.String.valueOf(i9).length();
        int i10 = this.f15775b;
        int length2 = java.lang.String.valueOf(i10).length();
        int i11 = this.f15776c;
        int length3 = java.lang.String.valueOf(i11).length();
        boolean z9 = this.f15777d;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 55 + length2 + 19 + length3 + 13 + java.lang.String.valueOf(z9).length() + 1);
        sb.append("ComplianceOptions{callerProductId=");
        sb.append(i9);
        sb.append(", dataOwnerProductId=");
        sb.append(i10);
        sb.append(", processingReason=");
        sb.append(i11);
        sb.append(", isUserData=");
        sb.append(z9);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f15774a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.n(parcel, 2, this.f15775b);
        A3.b.n(parcel, 3, this.f15776c);
        A3.b.c(parcel, 4, this.f15777d);
        A3.b.b(parcel, a9);
    }
}
