package com.google.android.gms.common.server.response;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zal extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.server.response.zal> CREATOR = new com.google.android.gms.common.server.response.d();

    /* renamed from: a, reason: collision with root package name */
    final int f16094a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.String f16095b;

    /* renamed from: c, reason: collision with root package name */
    final java.util.ArrayList f16096c;

    zal(int i9, java.lang.String str, java.util.ArrayList arrayList) {
        this.f16094a = i9;
        this.f16095b = str;
        this.f16096c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16094a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.w(parcel, 2, this.f16095b, false);
        A3.b.A(parcel, 3, this.f16096c, false);
        A3.b.b(parcel, a9);
    }

    zal(java.lang.String str, java.util.Map map) {
        java.util.ArrayList arrayList;
        this.f16094a = 1;
        this.f16095b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new java.util.ArrayList();
            for (java.lang.String str2 : map.keySet()) {
                arrayList.add(new com.google.android.gms.common.server.response.zam(str2, (com.google.android.gms.common.server.response.FastJsonResponse.Field) map.get(str2)));
            }
        }
        this.f16096c = arrayList;
    }
}
