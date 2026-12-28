package com.google.android.gms.cloudmessaging;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class CloudMessage extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.cloudmessaging.CloudMessage> CREATOR = new v3.b();

    /* renamed from: a, reason: collision with root package name */
    final android.content.Intent f15698a;

    public CloudMessage(android.content.Intent intent) {
        this.f15698a = intent;
    }

    public android.content.Intent I2() {
        return this.f15698a;
    }

    public java.lang.String J2() {
        java.lang.String stringExtra = this.f15698a.getStringExtra("google.message_id");
        return stringExtra == null ? this.f15698a.getStringExtra("message_id") : stringExtra;
    }

    final java.lang.Integer K2() {
        if (this.f15698a.hasExtra("google.product_id")) {
            return java.lang.Integer.valueOf(this.f15698a.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f15698a, i9, false);
        A3.b.b(parcel, a9);
    }
}
