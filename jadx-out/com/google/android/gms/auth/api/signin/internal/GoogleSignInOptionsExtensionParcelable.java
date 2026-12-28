package com.google.android.gms.auth.api.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> CREATOR = new com.google.android.gms.auth.api.signin.internal.a();

    /* renamed from: a, reason: collision with root package name */
    final int f15686a;

    /* renamed from: b, reason: collision with root package name */
    private int f15687b;

    /* renamed from: c, reason: collision with root package name */
    private android.os.Bundle f15688c;

    GoogleSignInOptionsExtensionParcelable(int i9, int i10, android.os.Bundle bundle) {
        this.f15686a = i9;
        this.f15687b = i10;
        this.f15688c = bundle;
    }

    public int getType() {
        return this.f15687b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15686a);
        A3.b.n(parcel, 2, getType());
        A3.b.f(parcel, 3, this.f15688c, false);
        A3.b.b(parcel, a9);
    }
}
