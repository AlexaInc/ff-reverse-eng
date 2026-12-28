package com.google.android.gms.drive.query;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Query extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.Query> CREATOR = new com.google.android.gms.drive.query.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzr f16225a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16226b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.drive.query.SortOrder f16227c;

    /* renamed from: d, reason: collision with root package name */
    final java.util.List f16228d;

    /* renamed from: e, reason: collision with root package name */
    final boolean f16229e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f16230f;

    /* renamed from: g, reason: collision with root package name */
    final boolean f16231g;

    Query(com.google.android.gms.drive.query.internal.zzr zzrVar, java.lang.String str, com.google.android.gms.drive.query.SortOrder sortOrder, java.util.List list, boolean z9, java.util.List list2, boolean z10) {
        this.f16225a = zzrVar;
        this.f16226b = str;
        this.f16227c = sortOrder;
        this.f16228d = list;
        this.f16229e = z9;
        this.f16230f = list2;
        this.f16231g = z10;
    }

    public java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "Query[%s,%s,PageToken=%s,Spaces=%s]", this.f16225a, this.f16227c, this.f16226b, this.f16230f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16225a, i9, false);
        A3.b.w(parcel, 3, this.f16226b, false);
        A3.b.u(parcel, 4, this.f16227c, i9, false);
        A3.b.y(parcel, 5, this.f16228d, false);
        A3.b.c(parcel, 6, this.f16229e);
        A3.b.A(parcel, 7, this.f16230f, false);
        A3.b.c(parcel, 8, this.f16231g);
        A3.b.b(parcel, a9);
    }
}
