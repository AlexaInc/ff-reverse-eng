package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PublicKeyCredentialParameters extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialParameters> CREATOR = new R3.j();

    /* renamed from: a, reason: collision with root package name */
    private final PublicKeyCredentialType f13323a;

    /* renamed from: b, reason: collision with root package name */
    private final COSEAlgorithmIdentifier f13324b;

    public PublicKeyCredentialParameters(String str, int i5) {
        AbstractC2546k.l(str);
        try {
            this.f13323a = PublicKeyCredentialType.l(str);
            AbstractC2546k.l(Integer.valueOf(i5));
            try {
                this.f13324b = COSEAlgorithmIdentifier.i(i5);
            } catch (COSEAlgorithmIdentifier.a e5) {
                throw new IllegalArgumentException(e5);
            }
        } catch (PublicKeyCredentialType.a e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public int I2() {
        return this.f13324b.l();
    }

    public String J2() {
        return this.f13323a.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialParameters)) {
            return false;
        }
        PublicKeyCredentialParameters publicKeyCredentialParameters = (PublicKeyCredentialParameters) obj;
        return this.f13323a.equals(publicKeyCredentialParameters.f13323a) && this.f13324b.equals(publicKeyCredentialParameters.f13324b);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13323a, this.f13324b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, J2(), false);
        A3.b.q(parcel, 3, Integer.valueOf(I2()), false);
        A3.b.b(parcel, a5);
    }
}
