package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzw extends com.google.android.gms.internal.auth.zzbz {
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.accounttransfer.zzw> CREATOR = new com.google.android.gms.auth.api.accounttransfer.d();

    /* renamed from: h, reason: collision with root package name */
    private static final java.util.HashMap f15540h;

    /* renamed from: a, reason: collision with root package name */
    final java.util.Set f15541a;

    /* renamed from: b, reason: collision with root package name */
    final int f15542b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f15543c;

    /* renamed from: d, reason: collision with root package name */
    private int f15544d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f15545e;

    /* renamed from: f, reason: collision with root package name */
    private android.app.PendingIntent f15546f;

    /* renamed from: g, reason: collision with root package name */
    private com.google.android.gms.auth.api.accounttransfer.DeviceMetaData f15547g;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        f15540h = hashMap;
        hashMap.put("accountType", com.google.android.gms.common.server.response.FastJsonResponse.Field.M2("accountType", 2));
        hashMap.put("status", com.google.android.gms.common.server.response.FastJsonResponse.Field.L2("status", 3));
        hashMap.put("transferBytes", com.google.android.gms.common.server.response.FastJsonResponse.Field.I2("transferBytes", 4));
    }

    zzw(java.util.Set set, int i9, java.lang.String str, int i10, byte[] bArr, android.app.PendingIntent pendingIntent, com.google.android.gms.auth.api.accounttransfer.DeviceMetaData deviceMetaData) {
        this.f15541a = set;
        this.f15542b = i9;
        this.f15543c = str;
        this.f15544d = i10;
        this.f15545e = bArr;
        this.f15546f = pendingIntent;
        this.f15547g = deviceMetaData;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ java.util.Map i() {
        return f15540h;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final java.lang.Object l(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        int O22 = field.O2();
        if (O22 == 1) {
            return java.lang.Integer.valueOf(this.f15542b);
        }
        if (O22 == 2) {
            return this.f15543c;
        }
        if (O22 == 3) {
            return java.lang.Integer.valueOf(this.f15544d);
        }
        if (O22 == 4) {
            return this.f15545e;
        }
        throw new java.lang.IllegalStateException("Unknown SafeParcelable id=" + field.O2());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean n(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        return this.f15541a.contains(java.lang.Integer.valueOf(field.O2()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        java.util.Set set = this.f15541a;
        if (set.contains(1)) {
            A3.b.n(parcel, 1, this.f15542b);
        }
        if (set.contains(2)) {
            A3.b.w(parcel, 2, this.f15543c, true);
        }
        if (set.contains(3)) {
            A3.b.n(parcel, 3, this.f15544d);
        }
        if (set.contains(4)) {
            A3.b.g(parcel, 4, this.f15545e, true);
        }
        if (set.contains(5)) {
            A3.b.u(parcel, 5, this.f15546f, i9, true);
        }
        if (set.contains(6)) {
            A3.b.u(parcel, 6, this.f15547g, i9, true);
        }
        A3.b.b(parcel, a9);
    }
}
