package com.google.android.gms.auth.api.identity;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class SavePasswordResult extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.SavePasswordResult> CREATOR = new q3.C3143d();

    /* renamed from: a, reason: collision with root package name */
    private final android.app.PendingIntent f15607a;

    public SavePasswordResult(android.app.PendingIntent pendingIntent) {
        this.f15607a = (android.app.PendingIntent) z3.AbstractC3519k.l(pendingIntent);
    }

    public android.app.PendingIntent I2() {
        return this.f15607a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.auth.api.identity.SavePasswordResult) {
            return z3.AbstractC3517i.a(this.f15607a, ((com.google.android.gms.auth.api.identity.SavePasswordResult) obj).f15607a);
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15607a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i9, false);
        A3.b.b(parcel, a9);
    }
}
