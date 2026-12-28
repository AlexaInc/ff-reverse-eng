package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SaveAccountLinkingTokenRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest> CREATOR = new com.google.android.gms.auth.api.identity.i();

    /* renamed from: a, reason: collision with root package name */
    private final android.app.PendingIntent f15597a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15598b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f15599c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f15600d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f15601e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15602f;

    SaveAccountLinkingTokenRequest(android.app.PendingIntent pendingIntent, java.lang.String str, java.lang.String str2, java.util.List list, java.lang.String str3, int i9) {
        this.f15597a = pendingIntent;
        this.f15598b = str;
        this.f15599c = str2;
        this.f15600d = list;
        this.f15601e = str3;
        this.f15602f = i9;
    }

    public android.app.PendingIntent I2() {
        return this.f15597a;
    }

    public java.util.List J2() {
        return this.f15600d;
    }

    public java.lang.String K2() {
        return this.f15599c;
    }

    public java.lang.String L2() {
        return this.f15598b;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest)) {
            return false;
        }
        com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest) obj;
        return this.f15600d.size() == saveAccountLinkingTokenRequest.f15600d.size() && this.f15600d.containsAll(saveAccountLinkingTokenRequest.f15600d) && z3.AbstractC3517i.a(this.f15597a, saveAccountLinkingTokenRequest.f15597a) && z3.AbstractC3517i.a(this.f15598b, saveAccountLinkingTokenRequest.f15598b) && z3.AbstractC3517i.a(this.f15599c, saveAccountLinkingTokenRequest.f15599c) && z3.AbstractC3517i.a(this.f15601e, saveAccountLinkingTokenRequest.f15601e) && this.f15602f == saveAccountLinkingTokenRequest.f15602f;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15597a, this.f15598b, this.f15599c, this.f15600d, this.f15601e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i9, false);
        A3.b.w(parcel, 2, L2(), false);
        A3.b.w(parcel, 3, K2(), false);
        A3.b.y(parcel, 4, J2(), false);
        A3.b.w(parcel, 5, this.f15601e, false);
        A3.b.n(parcel, 6, this.f15602f);
        A3.b.b(parcel, a9);
    }
}
