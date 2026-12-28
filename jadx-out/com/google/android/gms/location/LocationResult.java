package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class LocationResult extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f18725a;

    /* renamed from: b, reason: collision with root package name */
    static final java.util.List f18724b = java.util.Collections.EMPTY_LIST;

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationResult> CREATOR = new com.google.android.gms.location.d();

    LocationResult(java.util.List list) {
        this.f18725a = list;
    }

    public java.util.List I2() {
        return this.f18725a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.location.LocationResult)) {
            return false;
        }
        com.google.android.gms.location.LocationResult locationResult = (com.google.android.gms.location.LocationResult) obj;
        if (locationResult.f18725a.size() != this.f18725a.size()) {
            return false;
        }
        java.util.Iterator it = locationResult.f18725a.iterator();
        java.util.Iterator it2 = this.f18725a.iterator();
        while (it.hasNext()) {
            if (((android.location.Location) it2.next()).getTime() != ((android.location.Location) it.next()).getTime()) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        java.util.Iterator it = this.f18725a.iterator();
        int i9 = 17;
        while (it.hasNext()) {
            long time = ((android.location.Location) it.next()).getTime();
            i9 = (i9 * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i9;
    }

    public java.lang.String toString() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f18725a);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 27);
        sb.append("LocationResult[locations: ");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, I2(), false);
        A3.b.b(parcel, a9);
    }
}
