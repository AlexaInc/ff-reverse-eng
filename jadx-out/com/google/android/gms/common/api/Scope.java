package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Scope extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.api.Scope> CREATOR = new com.google.android.gms.common.api.g();

    /* renamed from: a, reason: collision with root package name */
    final int f15799a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15800b;

    Scope(int i9, java.lang.String str) {
        z3.AbstractC3519k.g(str, "scopeUri must not be null or empty");
        this.f15799a = i9;
        this.f15800b = str;
    }

    public java.lang.String I2() {
        return this.f15800b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.google.android.gms.common.api.Scope) {
            return this.f15800b.equals(((com.google.android.gms.common.api.Scope) obj).f15800b);
        }
        return false;
    }

    public int hashCode() {
        return this.f15800b.hashCode();
    }

    public java.lang.String toString() {
        return this.f15800b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f15799a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.b(parcel, a9);
    }

    public Scope(java.lang.String str) {
        this(1, str);
    }
}
