package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GeofencingRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.GeofencingRequest> CREATOR = new com.google.android.gms.location.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f18706a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18707b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18708c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f18709d;

    GeofencingRequest(java.util.List list, int i9, java.lang.String str, java.lang.String str2) {
        this.f18706a = list;
        this.f18707b = i9;
        this.f18708c = str;
        this.f18709d = str2;
    }

    public int I2() {
        return this.f18707b;
    }

    public java.lang.String toString() {
        return "GeofencingRequest[geofences=" + this.f18706a + ", initialTrigger=" + this.f18707b + ", tag=" + this.f18708c + ", attributionTag=" + this.f18709d + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f18706a, false);
        A3.b.n(parcel, 2, I2());
        A3.b.w(parcel, 3, this.f18708c, false);
        A3.b.w(parcel, 4, this.f18709d, false);
        A3.b.b(parcel, a9);
    }
}
