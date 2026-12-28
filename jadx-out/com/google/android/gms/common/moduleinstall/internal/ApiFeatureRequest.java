package com.google.android.gms.common.moduleinstall.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ApiFeatureRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest> CREATOR = new E3.c();

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.Comparator f16048e = new java.util.Comparator() { // from class: E3.b
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            com.google.android.gms.common.Feature feature = (com.google.android.gms.common.Feature) obj;
            com.google.android.gms.common.Feature feature2 = (com.google.android.gms.common.Feature) obj2;
            android.os.Parcelable.Creator<com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest> creator = com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest.CREATOR;
            return !feature.getName().equals(feature2.getName()) ? feature.getName().compareTo(feature2.getName()) : java.lang.Long.compare(feature.J2(), feature2.J2());
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f16049a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16050b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16051c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16052d;

    public ApiFeatureRequest(java.util.List list, boolean z9, java.lang.String str, java.lang.String str2) {
        z3.AbstractC3519k.l(list);
        this.f16049a = list;
        this.f16050b = z9;
        this.f16051c = str;
        this.f16052d = str2;
    }

    public static com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest I2(D3.d dVar) {
        return K2(dVar.a(), true);
    }

    static com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest K2(java.util.List list, boolean z9) {
        java.util.TreeSet treeSet = new java.util.TreeSet(f16048e);
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            java.util.Collections.addAll(treeSet, ((w3.InterfaceC3363d) it.next()).c());
        }
        return new com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest(new java.util.ArrayList(treeSet), z9, null, null);
    }

    public java.util.List J2() {
        return this.f16049a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null || !(obj instanceof com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest)) {
            return false;
        }
        com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest apiFeatureRequest = (com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest) obj;
        return this.f16050b == apiFeatureRequest.f16050b && z3.AbstractC3517i.a(this.f16049a, apiFeatureRequest.f16049a) && z3.AbstractC3517i.a(this.f16051c, apiFeatureRequest.f16051c) && z3.AbstractC3517i.a(this.f16052d, apiFeatureRequest.f16052d);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f16050b), this.f16049a, this.f16051c, this.f16052d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, J2(), false);
        A3.b.c(parcel, 2, this.f16050b);
        A3.b.w(parcel, 3, this.f16051c, false);
        A3.b.w(parcel, 4, this.f16052d, false);
        A3.b.b(parcel, a9);
    }
}
