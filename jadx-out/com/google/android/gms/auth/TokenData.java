package com.google.android.gms.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TokenData extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.TokenData> CREATOR = new com.google.android.gms.auth.d();

    /* renamed from: a, reason: collision with root package name */
    final int f15509a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15510b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Long f15511c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f15512d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f15513e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f15514f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f15515g;

    TokenData(int i9, java.lang.String str, java.lang.Long l9, boolean z9, boolean z10, java.util.List list, java.lang.String str2) {
        this.f15509a = i9;
        this.f15510b = z3.AbstractC3519k.f(str);
        this.f15511c = l9;
        this.f15512d = z9;
        this.f15513e = z10;
        this.f15514f = list;
        this.f15515g = str2;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.TokenData)) {
            return false;
        }
        com.google.android.gms.auth.TokenData tokenData = (com.google.android.gms.auth.TokenData) obj;
        return android.text.TextUtils.equals(this.f15510b, tokenData.f15510b) && z3.AbstractC3517i.a(this.f15511c, tokenData.f15511c) && this.f15512d == tokenData.f15512d && this.f15513e == tokenData.f15513e && z3.AbstractC3517i.a(this.f15514f, tokenData.f15514f) && z3.AbstractC3517i.a(this.f15515g, tokenData.f15515g);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f15510b, this.f15511c, java.lang.Boolean.valueOf(this.f15512d), java.lang.Boolean.valueOf(this.f15513e), this.f15514f, this.f15515g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15509a);
        A3.b.w(parcel, 2, this.f15510b, false);
        A3.b.s(parcel, 3, this.f15511c, false);
        A3.b.c(parcel, 4, this.f15512d);
        A3.b.c(parcel, 5, this.f15513e);
        A3.b.y(parcel, 6, this.f15514f, false);
        A3.b.w(parcel, 7, this.f15515g, false);
        A3.b.b(parcel, a9);
    }
}
