package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FidoAppIdExtension extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<FidoAppIdExtension> CREATOR = new R3.t();

    /* renamed from: a, reason: collision with root package name */
    private final String f13292a;

    public FidoAppIdExtension(String str) {
        this.f13292a = (String) AbstractC2546k.l(str);
    }

    public String I2() {
        return this.f13292a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof FidoAppIdExtension) {
            return this.f13292a.equals(((FidoAppIdExtension) obj).f13292a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13292a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.b(parcel, a5);
    }
}
