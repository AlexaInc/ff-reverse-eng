package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzu extends com.google.android.gms.internal.auth.zzbz {
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.accounttransfer.zzu> CREATOR = new com.google.android.gms.auth.api.accounttransfer.c();

    /* renamed from: g, reason: collision with root package name */
    private static final java.util.HashMap f15533g;

    /* renamed from: a, reason: collision with root package name */
    final java.util.Set f15534a;

    /* renamed from: b, reason: collision with root package name */
    final int f15535b;

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.auth.api.accounttransfer.zzw f15536c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.String f15537d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.String f15538e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.String f15539f;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        f15533g = hashMap;
        hashMap.put("authenticatorInfo", com.google.android.gms.common.server.response.FastJsonResponse.Field.J2("authenticatorInfo", 2, com.google.android.gms.auth.api.accounttransfer.zzw.class));
        hashMap.put("signature", com.google.android.gms.common.server.response.FastJsonResponse.Field.M2("signature", 3));
        hashMap.put("package", com.google.android.gms.common.server.response.FastJsonResponse.Field.M2("package", 4));
    }

    zzu(java.util.Set set, int i9, com.google.android.gms.auth.api.accounttransfer.zzw zzwVar, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f15534a = set;
        this.f15535b = i9;
        this.f15536c = zzwVar;
        this.f15537d = str;
        this.f15538e = str2;
        this.f15539f = str3;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ java.util.Map i() {
        return f15533g;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final java.lang.Object l(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        int O22 = field.O2();
        if (O22 == 1) {
            return java.lang.Integer.valueOf(this.f15535b);
        }
        if (O22 == 2) {
            return this.f15536c;
        }
        if (O22 == 3) {
            return this.f15537d;
        }
        if (O22 == 4) {
            return this.f15538e;
        }
        throw new java.lang.IllegalStateException("Unknown SafeParcelable id=" + field.O2());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean n(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        return this.f15534a.contains(java.lang.Integer.valueOf(field.O2()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        java.util.Set set = this.f15534a;
        if (set.contains(1)) {
            A3.b.n(parcel, 1, this.f15535b);
        }
        if (set.contains(2)) {
            A3.b.u(parcel, 2, this.f15536c, i9, true);
        }
        if (set.contains(3)) {
            A3.b.w(parcel, 3, this.f15537d, true);
        }
        if (set.contains(4)) {
            A3.b.w(parcel, 4, this.f15538e, true);
        }
        if (set.contains(5)) {
            A3.b.w(parcel, 5, this.f15539f, true);
        }
        A3.b.b(parcel, a9);
    }
}
