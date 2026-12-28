package com.google.android.gms.auth.api.identity;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class SavePasswordRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.SavePasswordRequest> CREATOR = new com.google.android.gms.auth.api.identity.j();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.auth.api.identity.SignInPassword f15604a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15605b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15606c;

    SavePasswordRequest(com.google.android.gms.auth.api.identity.SignInPassword signInPassword, java.lang.String str, int i9) {
        this.f15604a = (com.google.android.gms.auth.api.identity.SignInPassword) z3.AbstractC3519k.l(signInPassword);
        this.f15605b = str;
        this.f15606c = i9;
    }

    public com.google.android.gms.auth.api.identity.SignInPassword I2() {
        return this.f15604a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.identity.SavePasswordRequest)) {
            return false;
        }
        com.google.android.gms.auth.api.identity.SavePasswordRequest savePasswordRequest = (com.google.android.gms.auth.api.identity.SavePasswordRequest) obj;
        return z3.AbstractC3517i.a(this.f15604a, savePasswordRequest.f15604a) && z3.AbstractC3517i.a(this.f15605b, savePasswordRequest.f15605b) && this.f15606c == savePasswordRequest.f15606c;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15604a, this.f15605b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i9, false);
        A3.b.w(parcel, 2, this.f15605b, false);
        A3.b.n(parcel, 3, this.f15606c);
        A3.b.b(parcel, a9);
    }
}
