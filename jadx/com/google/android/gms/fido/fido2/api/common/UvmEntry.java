package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class UvmEntry extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UvmEntry> CREATOR = new m();

    /* renamed from: a, reason: collision with root package name */
    private final int f13360a;

    /* renamed from: b, reason: collision with root package name */
    private final short f13361b;

    /* renamed from: c, reason: collision with root package name */
    private final short f13362c;

    UvmEntry(int i5, short s5, short s6) {
        this.f13360a = i5;
        this.f13361b = s5;
        this.f13362c = s6;
    }

    public short I2() {
        return this.f13361b;
    }

    public short J2() {
        return this.f13362c;
    }

    public int K2() {
        return this.f13360a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UvmEntry)) {
            return false;
        }
        UvmEntry uvmEntry = (UvmEntry) obj;
        return this.f13360a == uvmEntry.f13360a && this.f13361b == uvmEntry.f13361b && this.f13362c == uvmEntry.f13362c;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f13360a), Short.valueOf(this.f13361b), Short.valueOf(this.f13362c));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, K2());
        A3.b.v(parcel, 2, I2());
        A3.b.v(parcel, 3, J2());
        A3.b.b(parcel, a5);
    }
}
