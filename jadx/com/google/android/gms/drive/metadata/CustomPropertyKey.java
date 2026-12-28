package com.google.android.gms.drive.metadata;

import A3.b;
import L3.d;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.regex.Pattern;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CustomPropertyKey extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CustomPropertyKey> CREATOR = new d();

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f13128c = Pattern.compile("[\\w.!@$%^&*()/-]+");

    /* renamed from: a, reason: collision with root package name */
    private final String f13129a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13130b;

    public CustomPropertyKey(String str, int i5) {
        AbstractC2546k.m(str, "key");
        AbstractC2546k.b(f13128c.matcher(str).matches(), "key name characters must be alphanumeric or one of .!@$%^&*()-_/");
        boolean z5 = true;
        if (i5 != 0 && i5 != 1) {
            z5 = false;
        }
        AbstractC2546k.b(z5, "visibility must be either PUBLIC or PRIVATE");
        this.f13129a = str;
        this.f13130b = i5;
    }

    public String I2() {
        return this.f13129a;
    }

    public int J2() {
        return this.f13130b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            CustomPropertyKey customPropertyKey = (CustomPropertyKey) obj;
            if (customPropertyKey.I2().equals(this.f13129a) && customPropertyKey.J2() == this.f13130b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f13129a;
        int i5 = this.f13130b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11);
        sb.append(str);
        sb.append(i5);
        return sb.toString().hashCode();
    }

    public String toString() {
        String str = this.f13129a;
        int i5 = this.f13130b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31);
        sb.append("CustomPropertyKey(");
        sb.append(str);
        sb.append(",");
        sb.append(i5);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f13129a, false);
        b.n(parcel, 3, this.f13130b);
        b.b(parcel, a5);
    }
}
