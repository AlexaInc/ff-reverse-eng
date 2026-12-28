package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzf extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.internal.zzf> CREATOR = new O3.b();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16249a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16250b;

    public zzf(java.lang.String str, boolean z9) {
        this.f16249a = str;
        this.f16250b = z9;
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "FieldWithSortOrder[%s %s]", this.f16249a, this.f16250b ? "ASC" : "DESC");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f16249a, false);
        A3.b.c(parcel, 2, this.f16250b);
        A3.b.b(parcel, a9);
    }
}
