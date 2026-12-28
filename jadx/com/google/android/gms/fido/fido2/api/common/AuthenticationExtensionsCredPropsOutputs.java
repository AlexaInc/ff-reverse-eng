package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AuthenticationExtensionsCredPropsOutputs extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensionsCredPropsOutputs> CREATOR = new R3.o();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f13254a;

    public AuthenticationExtensionsCredPropsOutputs(boolean z5) {
        this.f13254a = z5;
    }

    public boolean I2() {
        return this.f13254a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AuthenticationExtensionsCredPropsOutputs) && this.f13254a == ((AuthenticationExtensionsCredPropsOutputs) obj).f13254a;
    }

    public int hashCode() {
        return AbstractC2544i.b(Boolean.valueOf(this.f13254a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.c(parcel, 1, I2());
        A3.b.b(parcel, a5);
    }
}
