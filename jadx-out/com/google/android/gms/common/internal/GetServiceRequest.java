package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GetServiceRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.GetServiceRequest> CREATOR = new com.google.android.gms.common.internal.z();

    /* renamed from: x, reason: collision with root package name */
    static final com.google.android.gms.common.api.Scope[] f15908x = new com.google.android.gms.common.api.Scope[0];

    /* renamed from: y, reason: collision with root package name */
    static final com.google.android.gms.common.Feature[] f15909y = new com.google.android.gms.common.Feature[0];

    /* renamed from: a, reason: collision with root package name */
    final int f15910a;

    /* renamed from: b, reason: collision with root package name */
    final int f15911b;

    /* renamed from: c, reason: collision with root package name */
    final int f15912c;

    /* renamed from: d, reason: collision with root package name */
    java.lang.String f15913d;

    /* renamed from: e, reason: collision with root package name */
    android.os.IBinder f15914e;

    /* renamed from: f, reason: collision with root package name */
    com.google.android.gms.common.api.Scope[] f15915f;

    /* renamed from: g, reason: collision with root package name */
    android.os.Bundle f15916g;

    /* renamed from: h, reason: collision with root package name */
    android.accounts.Account f15917h;

    /* renamed from: i, reason: collision with root package name */
    com.google.android.gms.common.Feature[] f15918i;

    /* renamed from: j, reason: collision with root package name */
    com.google.android.gms.common.Feature[] f15919j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f15920k;

    /* renamed from: l, reason: collision with root package name */
    final int f15921l;

    /* renamed from: v, reason: collision with root package name */
    boolean f15922v;

    /* renamed from: w, reason: collision with root package name */
    private final java.lang.String f15923w;

    GetServiceRequest(int i9, int i10, int i11, java.lang.String str, android.os.IBinder iBinder, com.google.android.gms.common.api.Scope[] scopeArr, android.os.Bundle bundle, android.accounts.Account account, com.google.android.gms.common.Feature[] featureArr, com.google.android.gms.common.Feature[] featureArr2, boolean z9, int i12, boolean z10, java.lang.String str2) {
        scopeArr = scopeArr == null ? f15908x : scopeArr;
        bundle = bundle == null ? new android.os.Bundle() : bundle;
        featureArr = featureArr == null ? f15909y : featureArr;
        featureArr2 = featureArr2 == null ? f15909y : featureArr2;
        this.f15910a = i9;
        this.f15911b = i10;
        this.f15912c = i11;
        if ("com.google.android.gms".equals(str)) {
            this.f15913d = "com.google.android.gms";
        } else {
            this.f15913d = str;
        }
        if (i9 < 2) {
            this.f15917h = iBinder != null ? com.google.android.gms.common.internal.AbstractBinderC1175a.k(com.google.android.gms.common.internal.InterfaceC1179e.a.g(iBinder)) : null;
        } else {
            this.f15914e = iBinder;
            this.f15917h = account;
        }
        this.f15915f = scopeArr;
        this.f15916g = bundle;
        this.f15918i = featureArr;
        this.f15919j = featureArr2;
        this.f15920k = z9;
        this.f15921l = i12;
        this.f15922v = z10;
        this.f15923w = str2;
    }

    public java.lang.String I2() {
        return this.f15923w;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.common.internal.z.a(this, parcel, i9);
    }
}
