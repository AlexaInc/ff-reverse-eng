package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new g();

    /* renamed from: a, reason: collision with root package name */
    final int f12716a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12717b;

    Scope(int i5, String str) {
        AbstractC2546k.g(str, "scopeUri must not be null or empty");
        this.f12716a = i5;
        this.f12717b = str;
    }

    public String I2() {
        return this.f12717b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f12717b.equals(((Scope) obj).f12717b);
        }
        return false;
    }

    public int hashCode() {
        return this.f12717b.hashCode();
    }

    public String toString() {
        return this.f12717b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12716a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.b(parcel, a5);
    }

    public Scope(String str) {
        this(1, str);
    }
}
