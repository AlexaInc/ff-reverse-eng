package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import g4.AbstractC1515h;
import g4.C;
import g4.C1514g;
import java.util.Arrays;
import z3.AbstractC2544i;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RegisterResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = new i();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f13426a;

    /* renamed from: b, reason: collision with root package name */
    private final ProtocolVersion f13427b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13428c;

    RegisterResponseData(byte[] bArr, String str, String str2) {
        this.f13426a = bArr;
        try {
            this.f13427b = ProtocolVersion.l(str);
            this.f13428c = str2;
        } catch (ProtocolVersion.a e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public String I2() {
        return this.f13428c;
    }

    public byte[] J2() {
        return this.f13426a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RegisterResponseData)) {
            return false;
        }
        RegisterResponseData registerResponseData = (RegisterResponseData) obj;
        return AbstractC2544i.a(this.f13427b, registerResponseData.f13427b) && Arrays.equals(this.f13426a, registerResponseData.f13426a) && AbstractC2544i.a(this.f13428c, registerResponseData.f13428c);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13427b, Integer.valueOf(Arrays.hashCode(this.f13426a)), this.f13428c);
    }

    public String toString() {
        C1514g a5 = AbstractC1515h.a(this);
        a5.b("protocolVersion", this.f13427b);
        C c5 = C.c();
        byte[] bArr = this.f13426a;
        a5.b("registerData", c5.d(bArr, 0, bArr.length));
        String str = this.f13428c;
        if (str != null) {
            a5.b("clientDataString", str);
        }
        return a5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.g(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, this.f13427b.toString(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a5);
    }
}
