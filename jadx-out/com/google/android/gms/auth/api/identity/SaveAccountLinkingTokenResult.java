package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SaveAccountLinkingTokenResult extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult> CREATOR = new q3.C3142c();

    /* renamed from: a, reason: collision with root package name */
    private final android.app.PendingIntent f15603a;

    public SaveAccountLinkingTokenResult(android.app.PendingIntent pendingIntent) {
        this.f15603a = pendingIntent;
    }

    public android.app.PendingIntent I2() {
        return this.f15603a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult) {
            return z3.AbstractC3517i.a(this.f15603a, ((com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult) obj).f15603a);
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15603a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i9, false);
        A3.b.b(parcel, a9);
    }
}
