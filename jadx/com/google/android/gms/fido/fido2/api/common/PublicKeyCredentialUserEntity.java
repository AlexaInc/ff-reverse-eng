package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PublicKeyCredentialUserEntity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialUserEntity> CREATOR = new R3.l();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f13340a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13341b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13342c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13343d;

    public PublicKeyCredentialUserEntity(byte[] bArr, String str, String str2, String str3) {
        this.f13340a = (byte[]) AbstractC2546k.l(bArr);
        this.f13341b = (String) AbstractC2546k.l(str);
        this.f13342c = str2;
        this.f13343d = (String) AbstractC2546k.l(str3);
    }

    public String I2() {
        return this.f13342c;
    }

    public byte[] J2() {
        return this.f13340a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialUserEntity)) {
            return false;
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) obj;
        return Arrays.equals(this.f13340a, publicKeyCredentialUserEntity.f13340a) && AbstractC2544i.a(this.f13341b, publicKeyCredentialUserEntity.f13341b) && AbstractC2544i.a(this.f13342c, publicKeyCredentialUserEntity.f13342c) && AbstractC2544i.a(this.f13343d, publicKeyCredentialUserEntity.f13343d);
    }

    public String getName() {
        return this.f13341b;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13340a, this.f13341b, this.f13342c, this.f13343d);
    }

    public String k() {
        return this.f13343d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.g(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, getName(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.w(parcel, 5, k(), false);
        A3.b.b(parcel, a5);
    }
}
