package com.google.android.gms.common.server.response;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zan extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.server.response.zan> CREATOR = new com.google.android.gms.common.server.response.c();

    /* renamed from: a, reason: collision with root package name */
    final int f16100a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.HashMap f16101b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16102c;

    zan(int i9, java.util.ArrayList arrayList, java.lang.String str) {
        this.f16100a = i9;
        java.util.HashMap hashMap = new java.util.HashMap();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.google.android.gms.common.server.response.zal zalVar = (com.google.android.gms.common.server.response.zal) arrayList.get(i10);
            java.lang.String str2 = zalVar.f16095b;
            java.util.HashMap hashMap2 = new java.util.HashMap();
            int size2 = ((java.util.ArrayList) z3.AbstractC3519k.l(zalVar.f16096c)).size();
            for (int i11 = 0; i11 < size2; i11++) {
                com.google.android.gms.common.server.response.zam zamVar = (com.google.android.gms.common.server.response.zam) zalVar.f16096c.get(i11);
                hashMap2.put(zamVar.f16098b, zamVar.f16099c);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f16101b = hashMap;
        this.f16102c = (java.lang.String) z3.AbstractC3519k.l(str);
        K2();
    }

    public final java.lang.String I2() {
        return this.f16102c;
    }

    public final java.util.Map J2(java.lang.String str) {
        return (java.util.Map) this.f16101b.get(str);
    }

    public final void K2() {
        java.util.Iterator it = this.f16101b.keySet().iterator();
        while (it.hasNext()) {
            java.util.Map map = (java.util.Map) this.f16101b.get((java.lang.String) it.next());
            java.util.Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((com.google.android.gms.common.server.response.FastJsonResponse.Field) map.get((java.lang.String) it2.next())).U2(this);
            }
        }
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.lang.String str : this.f16101b.keySet()) {
            sb.append(str);
            sb.append(":\n");
            java.util.Map map = (java.util.Map) this.f16101b.get(str);
            for (java.lang.String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16100a);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : this.f16101b.keySet()) {
            arrayList.add(new com.google.android.gms.common.server.response.zal(str, (java.util.Map) this.f16101b.get(str)));
        }
        A3.b.A(parcel, 2, arrayList, false);
        A3.b.w(parcel, 3, this.f16102c, false);
        A3.b.b(parcel, a9);
    }
}
