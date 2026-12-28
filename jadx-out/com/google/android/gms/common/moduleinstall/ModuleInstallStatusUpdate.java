package com.google.android.gms.common.moduleinstall;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ModuleInstallStatusUpdate extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate> CREATOR = new D3.i();

    /* renamed from: a, reason: collision with root package name */
    private final int f16040a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16041b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Long f16042c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Long f16043d;

    /* renamed from: e, reason: collision with root package name */
    private final int f16044e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate.a f16045f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final long f16046a;

        /* renamed from: b, reason: collision with root package name */
        private final long f16047b;

        a(long j9, long j10) {
            z3.AbstractC3519k.o(j10);
            this.f16046a = j9;
            this.f16047b = j10;
        }
    }

    public ModuleInstallStatusUpdate(int i9, int i10, java.lang.Long l9, java.lang.Long l10, int i11) {
        this.f16040a = i9;
        this.f16041b = i10;
        this.f16042c = l9;
        this.f16043d = l10;
        this.f16044e = i11;
        this.f16045f = (l9 == null || l10 == null || l10.longValue() == 0) ? null : new com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate.a(l9.longValue(), l10.longValue());
    }

    public int I2() {
        return this.f16044e;
    }

    public int J2() {
        return this.f16041b;
    }

    public int K2() {
        return this.f16040a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, K2());
        A3.b.n(parcel, 2, J2());
        A3.b.s(parcel, 3, this.f16042c, false);
        A3.b.s(parcel, 4, this.f16043d, false);
        A3.b.n(parcel, 5, I2());
        A3.b.b(parcel, a9);
    }
}
