package com.google.android.gms.drive.metadata;

/* loaded from: /home/user/ff_apk/classes.dex */
public class CustomPropertyKey extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.metadata.CustomPropertyKey> CREATOR = new L3.d();

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.regex.Pattern f16211c = java.util.regex.Pattern.compile("[\\w.!@$%^&*()/-]+");

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16212a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16213b;

    public CustomPropertyKey(java.lang.String str, int i9) {
        z3.AbstractC3519k.m(str, "key");
        z3.AbstractC3519k.b(f16211c.matcher(str).matches(), "key name characters must be alphanumeric or one of .!@$%^&*()-_/");
        boolean z9 = true;
        if (i9 != 0 && i9 != 1) {
            z9 = false;
        }
        z3.AbstractC3519k.b(z9, "visibility must be either PUBLIC or PRIVATE");
        this.f16212a = str;
        this.f16213b = i9;
    }

    public java.lang.String I2() {
        return this.f16212a;
    }

    public int J2() {
        return this.f16213b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            com.google.android.gms.drive.metadata.CustomPropertyKey customPropertyKey = (com.google.android.gms.drive.metadata.CustomPropertyKey) obj;
            if (customPropertyKey.I2().equals(this.f16212a) && customPropertyKey.J2() == this.f16213b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        java.lang.String str = this.f16212a;
        int i9 = this.f16213b;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 11);
        sb.append(str);
        sb.append(i9);
        return sb.toString().hashCode();
    }

    public java.lang.String toString() {
        java.lang.String str = this.f16212a;
        int i9 = this.f16213b;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 31);
        sb.append("CustomPropertyKey(");
        sb.append(str);
        sb.append(",");
        sb.append(i9);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f16212a, false);
        A3.b.n(parcel, 3, this.f16213b);
        A3.b.b(parcel, a9);
    }
}
