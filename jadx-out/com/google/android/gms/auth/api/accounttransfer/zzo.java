package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzo extends com.google.android.gms.internal.auth.zzbz {
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.accounttransfer.zzo> CREATOR = new com.google.android.gms.auth.api.accounttransfer.a();

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.HashMap f15520f;

    /* renamed from: a, reason: collision with root package name */
    final java.util.Set f15521a;

    /* renamed from: b, reason: collision with root package name */
    final int f15522b;

    /* renamed from: c, reason: collision with root package name */
    private java.util.ArrayList f15523c;

    /* renamed from: d, reason: collision with root package name */
    private int f15524d;

    /* renamed from: e, reason: collision with root package name */
    private com.google.android.gms.auth.api.accounttransfer.zzs f15525e;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        f15520f = hashMap;
        hashMap.put("authenticatorData", com.google.android.gms.common.server.response.FastJsonResponse.Field.K2("authenticatorData", 2, com.google.android.gms.auth.api.accounttransfer.zzu.class));
        hashMap.put("progress", com.google.android.gms.common.server.response.FastJsonResponse.Field.J2("progress", 4, com.google.android.gms.auth.api.accounttransfer.zzs.class));
    }

    zzo(java.util.Set set, int i9, java.util.ArrayList arrayList, int i10, com.google.android.gms.auth.api.accounttransfer.zzs zzsVar) {
        this.f15521a = set;
        this.f15522b = i9;
        this.f15523c = arrayList;
        this.f15524d = i10;
        this.f15525e = zzsVar;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ java.util.Map i() {
        return f15520f;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final java.lang.Object l(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        int O22 = field.O2();
        if (O22 == 1) {
            return java.lang.Integer.valueOf(this.f15522b);
        }
        if (O22 == 2) {
            return this.f15523c;
        }
        if (O22 == 4) {
            return this.f15525e;
        }
        throw new java.lang.IllegalStateException("Unknown SafeParcelable id=" + field.O2());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean n(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        return this.f15521a.contains(java.lang.Integer.valueOf(field.O2()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        java.util.Set set = this.f15521a;
        if (set.contains(1)) {
            A3.b.n(parcel, 1, this.f15522b);
        }
        if (set.contains(2)) {
            A3.b.A(parcel, 2, this.f15523c, true);
        }
        if (set.contains(3)) {
            A3.b.n(parcel, 3, this.f15524d);
        }
        if (set.contains(4)) {
            A3.b.u(parcel, 4, this.f15525e, i9, true);
        }
        A3.b.b(parcel, a9);
    }
}
