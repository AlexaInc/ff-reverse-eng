package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AuthenticationExtensionsClientOutputs extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensionsClientOutputs> CREATOR = new n();

    /* renamed from: a, reason: collision with root package name */
    private final UvmEntries f13250a;

    /* renamed from: b, reason: collision with root package name */
    private final zzf f13251b;

    /* renamed from: c, reason: collision with root package name */
    private final AuthenticationExtensionsCredPropsOutputs f13252c;

    /* renamed from: d, reason: collision with root package name */
    private final zzh f13253d;

    AuthenticationExtensionsClientOutputs(UvmEntries uvmEntries, zzf zzfVar, AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs, zzh zzhVar) {
        this.f13250a = uvmEntries;
        this.f13251b = zzfVar;
        this.f13252c = authenticationExtensionsCredPropsOutputs;
        this.f13253d = zzhVar;
    }

    public AuthenticationExtensionsCredPropsOutputs I2() {
        return this.f13252c;
    }

    public UvmEntries J2() {
        return this.f13250a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensionsClientOutputs)) {
            return false;
        }
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) obj;
        return AbstractC2544i.a(this.f13250a, authenticationExtensionsClientOutputs.f13250a) && AbstractC2544i.a(this.f13251b, authenticationExtensionsClientOutputs.f13251b) && AbstractC2544i.a(this.f13252c, authenticationExtensionsClientOutputs.f13252c) && AbstractC2544i.a(this.f13253d, authenticationExtensionsClientOutputs.f13253d);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13250a, this.f13251b, this.f13252c, this.f13253d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, J2(), i5, false);
        A3.b.u(parcel, 2, this.f13251b, i5, false);
        A3.b.u(parcel, 3, I2(), i5, false);
        A3.b.u(parcel, 4, this.f13253d, i5, false);
        A3.b.b(parcel, a5);
    }
}
