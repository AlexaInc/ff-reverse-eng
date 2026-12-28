package com.google.android.gms.common.moduleinstall;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ModuleInstallIntentResponse extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse> CREATOR = new D3.f();

    /* renamed from: a, reason: collision with root package name */
    private final android.app.PendingIntent f16037a;

    public ModuleInstallIntentResponse(android.app.PendingIntent pendingIntent) {
        this.f16037a = pendingIntent;
    }

    public android.app.PendingIntent I2() {
        return this.f16037a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i9, false);
        A3.b.b(parcel, a9);
    }
}
