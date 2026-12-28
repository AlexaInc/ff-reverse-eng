package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import g4.I;
import java.util.Arrays;
import java.util.List;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    private final PublicKeyCredentialType f13320a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f13321b;

    /* renamed from: c, reason: collision with root package name */
    private final List f13322c;

    /* renamed from: d, reason: collision with root package name */
    private static final g4.r f13319d = g4.r.j(I.f18927a, I.f18928b);

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR = new R3.i();

    public PublicKeyCredentialDescriptor(String str, byte[] bArr, List list) {
        AbstractC2546k.l(str);
        try {
            this.f13320a = PublicKeyCredentialType.l(str);
            this.f13321b = (byte[]) AbstractC2546k.l(bArr);
            this.f13322c = list;
        } catch (PublicKeyCredentialType.a e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public byte[] I2() {
        return this.f13321b;
    }

    public List J2() {
        return this.f13322c;
    }

    public String K2() {
        return this.f13320a.toString();
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof PublicKeyCredentialDescriptor)) {
            return false;
        }
        PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (PublicKeyCredentialDescriptor) obj;
        if (!this.f13320a.equals(publicKeyCredentialDescriptor.f13320a) || !Arrays.equals(this.f13321b, publicKeyCredentialDescriptor.f13321b)) {
            return false;
        }
        List list2 = this.f13322c;
        if (list2 == null && publicKeyCredentialDescriptor.f13322c == null) {
            return true;
        }
        return list2 != null && (list = publicKeyCredentialDescriptor.f13322c) != null && list2.containsAll(list) && publicKeyCredentialDescriptor.f13322c.containsAll(this.f13322c);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13320a, Integer.valueOf(Arrays.hashCode(this.f13321b)), this.f13322c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, K2(), false);
        A3.b.g(parcel, 3, I2(), false);
        A3.b.A(parcel, 4, J2(), false);
        A3.b.b(parcel, a5);
    }
}
