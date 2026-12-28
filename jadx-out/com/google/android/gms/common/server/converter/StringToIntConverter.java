package com.google.android.gms.common.server.converter;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class StringToIntConverter extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.server.response.FastJsonResponse.a {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.server.converter.StringToIntConverter> CREATOR = new com.google.android.gms.common.server.converter.b();

    /* renamed from: a, reason: collision with root package name */
    final int f16068a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.HashMap f16069b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final android.util.SparseArray f16070c = new android.util.SparseArray();

    StringToIntConverter(int i9, java.util.ArrayList arrayList) {
        this.f16068a = i9;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.google.android.gms.common.server.converter.zac zacVar = (com.google.android.gms.common.server.converter.zac) arrayList.get(i10);
            I2(zacVar.f16074b, zacVar.f16075c);
        }
    }

    public com.google.android.gms.common.server.converter.StringToIntConverter I2(java.lang.String str, int i9) {
        this.f16069b.put(str, java.lang.Integer.valueOf(i9));
        this.f16070c.put(i9, str);
        return this;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final /* bridge */ /* synthetic */ java.lang.Object Y(java.lang.Object obj) {
        java.lang.String str = (java.lang.String) this.f16070c.get(((java.lang.Integer) obj).intValue());
        return (str == null && this.f16069b.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16068a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : this.f16069b.keySet()) {
            arrayList.add(new com.google.android.gms.common.server.converter.zac(str, ((java.lang.Integer) this.f16069b.get(str)).intValue()));
        }
        A3.b.A(parcel, 2, arrayList, false);
        A3.b.b(parcel, a9);
    }
}
