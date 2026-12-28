package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PublicKeyCredentialRpEntity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialRpEntity> CREATOR = new R3.k();

    /* renamed from: a, reason: collision with root package name */
    private final String f13334a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13335b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13336c;

    public PublicKeyCredentialRpEntity(String str, String str2, String str3) {
        this.f13334a = (String) AbstractC2546k.l(str);
        this.f13335b = (String) AbstractC2546k.l(str2);
        this.f13336c = str3;
    }

    public String I2() {
        return this.f13336c;
    }

    public String J2() {
        return this.f13334a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialRpEntity)) {
            return false;
        }
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) obj;
        return AbstractC2544i.a(this.f13334a, publicKeyCredentialRpEntity.f13334a) && AbstractC2544i.a(this.f13335b, publicKeyCredentialRpEntity.f13335b) && AbstractC2544i.a(this.f13336c, publicKeyCredentialRpEntity.f13336c);
    }

    public String getName() {
        return this.f13335b;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13334a, this.f13335b, this.f13336c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, getName(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a5);
    }
}
