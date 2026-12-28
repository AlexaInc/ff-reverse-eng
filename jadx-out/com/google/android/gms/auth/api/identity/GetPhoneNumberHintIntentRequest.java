package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GetPhoneNumberHintIntentRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest> CREATOR = new com.google.android.gms.auth.api.identity.c();

    /* renamed from: a, reason: collision with root package name */
    private final int f15590a;

    GetPhoneNumberHintIntentRequest(int i9) {
        this.f15590a = i9;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest) {
            return z3.AbstractC3517i.a(java.lang.Integer.valueOf(this.f15590a), java.lang.Integer.valueOf(((com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest) obj).f15590a));
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f15590a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f15590a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.b(parcel, a9);
    }
}
