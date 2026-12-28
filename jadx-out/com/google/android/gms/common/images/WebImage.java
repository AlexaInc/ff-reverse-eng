package com.google.android.gms.common.images;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class WebImage extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.images.WebImage> CREATOR = new com.google.android.gms.common.images.c();

    /* renamed from: a, reason: collision with root package name */
    final int f15869a;

    /* renamed from: b, reason: collision with root package name */
    private final android.net.Uri f15870b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15871c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15872d;

    WebImage(int i9, android.net.Uri uri, int i10, int i11) {
        this.f15869a = i9;
        this.f15870b = uri;
        this.f15871c = i10;
        this.f15872d = i11;
    }

    public int I2() {
        return this.f15872d;
    }

    public android.net.Uri J2() {
        return this.f15870b;
    }

    public int K2() {
        return this.f15871c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof com.google.android.gms.common.images.WebImage)) {
            com.google.android.gms.common.images.WebImage webImage = (com.google.android.gms.common.images.WebImage) obj;
            if (z3.AbstractC3517i.a(this.f15870b, webImage.f15870b) && this.f15871c == webImage.f15871c && this.f15872d == webImage.f15872d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15870b, java.lang.Integer.valueOf(this.f15871c), java.lang.Integer.valueOf(this.f15872d));
    }

    public java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "Image %dx%d %s", java.lang.Integer.valueOf(this.f15871c), java.lang.Integer.valueOf(this.f15872d), this.f15870b.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f15869a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.u(parcel, 2, J2(), i9, false);
        A3.b.n(parcel, 3, K2());
        A3.b.n(parcel, 4, I2());
        A3.b.b(parcel, a9);
    }
}
