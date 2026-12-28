package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import g4.AbstractC1515h;
import g4.C;
import g4.C1514g;
import java.util.Arrays;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SignResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<SignResponseData> CREATOR = new S3.b();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f13440a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13441b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13442c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f13443d;

    public SignResponseData(byte[] bArr, String str, byte[] bArr2, byte[] bArr3) {
        this.f13440a = (byte[]) AbstractC2546k.l(bArr);
        this.f13441b = (String) AbstractC2546k.l(str);
        this.f13442c = (byte[]) AbstractC2546k.l(bArr2);
        this.f13443d = (byte[]) AbstractC2546k.l(bArr3);
    }

    public String I2() {
        return this.f13441b;
    }

    public byte[] J2() {
        return this.f13440a;
    }

    public byte[] K2() {
        return this.f13442c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignResponseData)) {
            return false;
        }
        SignResponseData signResponseData = (SignResponseData) obj;
        return Arrays.equals(this.f13440a, signResponseData.f13440a) && AbstractC2544i.a(this.f13441b, signResponseData.f13441b) && Arrays.equals(this.f13442c, signResponseData.f13442c) && Arrays.equals(this.f13443d, signResponseData.f13443d);
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(Arrays.hashCode(this.f13440a)), this.f13441b, Integer.valueOf(Arrays.hashCode(this.f13442c)), Integer.valueOf(Arrays.hashCode(this.f13443d)));
    }

    public String toString() {
        C1514g a5 = AbstractC1515h.a(this);
        C c5 = C.c();
        byte[] bArr = this.f13440a;
        a5.b("keyHandle", c5.d(bArr, 0, bArr.length));
        a5.b("clientDataString", this.f13441b);
        C c6 = C.c();
        byte[] bArr2 = this.f13442c;
        a5.b("signatureData", c6.d(bArr2, 0, bArr2.length));
        C c7 = C.c();
        byte[] bArr3 = this.f13443d;
        a5.b("application", c7.d(bArr3, 0, bArr3.length));
        return a5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.g(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, I2(), false);
        A3.b.g(parcel, 4, K2(), false);
        A3.b.g(parcel, 5, this.f13443d, false);
        A3.b.b(parcel, a5);
    }
}
