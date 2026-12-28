package com.google.android.gms.drive.query;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SortOrder extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.SortOrder> CREATOR = new com.google.android.gms.drive.query.b();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f16232a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16233b;

    SortOrder(java.util.List list, boolean z9) {
        this.f16232a = list;
        this.f16233b = z9;
    }

    public java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "SortOrder[%s, %s]", android.text.TextUtils.join(",", this.f16232a), java.lang.Boolean.valueOf(this.f16233b));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f16232a, false);
        A3.b.c(parcel, 2, this.f16233b);
        A3.b.b(parcel, a9);
    }
}
