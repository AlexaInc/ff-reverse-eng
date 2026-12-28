package com.google.android.gms.common.moduleinstall;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ModuleInstallResponse extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.moduleinstall.ModuleInstallResponse> CREATOR = new D3.h();

    /* renamed from: a, reason: collision with root package name */
    private final int f16038a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16039b;

    public ModuleInstallResponse(int i9) {
        this(i9, false);
    }

    public int I2() {
        return this.f16038a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, I2());
        A3.b.c(parcel, 2, this.f16039b);
        A3.b.b(parcel, a9);
    }

    public ModuleInstallResponse(int i9, boolean z9) {
        this.f16038a = i9;
        this.f16039b = z9;
    }
}
