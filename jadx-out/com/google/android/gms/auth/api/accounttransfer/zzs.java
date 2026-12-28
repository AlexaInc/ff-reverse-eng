package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzs extends com.google.android.gms.internal.auth.zzbz {
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.accounttransfer.zzs> CREATOR = new com.google.android.gms.auth.api.accounttransfer.b();

    /* renamed from: g, reason: collision with root package name */
    private static final y.C3465a f15526g;

    /* renamed from: a, reason: collision with root package name */
    final int f15527a;

    /* renamed from: b, reason: collision with root package name */
    private java.util.List f15528b;

    /* renamed from: c, reason: collision with root package name */
    private java.util.List f15529c;

    /* renamed from: d, reason: collision with root package name */
    private java.util.List f15530d;

    /* renamed from: e, reason: collision with root package name */
    private java.util.List f15531e;

    /* renamed from: f, reason: collision with root package name */
    private java.util.List f15532f;

    static {
        y.C3465a c3465a = new y.C3465a();
        f15526g = c3465a;
        c3465a.put("registered", com.google.android.gms.common.server.response.FastJsonResponse.Field.N2("registered", 2));
        c3465a.put("in_progress", com.google.android.gms.common.server.response.FastJsonResponse.Field.N2("in_progress", 3));
        c3465a.put("success", com.google.android.gms.common.server.response.FastJsonResponse.Field.N2("success", 4));
        c3465a.put("failed", com.google.android.gms.common.server.response.FastJsonResponse.Field.N2("failed", 5));
        c3465a.put("escrowed", com.google.android.gms.common.server.response.FastJsonResponse.Field.N2("escrowed", 6));
    }

    zzs(int i9, java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4, java.util.List list5) {
        this.f15527a = i9;
        this.f15528b = list;
        this.f15529c = list2;
        this.f15530d = list3;
        this.f15531e = list4;
        this.f15532f = list5;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final java.util.Map i() {
        return f15526g;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final java.lang.Object l(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        switch (field.O2()) {
            case 1:
                return java.lang.Integer.valueOf(this.f15527a);
            case 2:
                return this.f15528b;
            case 3:
                return this.f15529c;
            case 4:
                return this.f15530d;
            case 5:
                return this.f15531e;
            case 6:
                return this.f15532f;
            default:
                throw new java.lang.IllegalStateException("Unknown SafeParcelable id=" + field.O2());
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean n(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15527a);
        A3.b.y(parcel, 2, this.f15528b, false);
        A3.b.y(parcel, 3, this.f15529c, false);
        A3.b.y(parcel, 4, this.f15530d, false);
        A3.b.y(parcel, 5, this.f15531e, false);
        A3.b.y(parcel, 6, this.f15532f, false);
        A3.b.b(parcel, a9);
    }
}
