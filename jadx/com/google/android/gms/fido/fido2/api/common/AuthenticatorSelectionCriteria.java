package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AuthenticatorSelectionCriteria extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorSelectionCriteria> CREATOR = new s();

    /* renamed from: a, reason: collision with root package name */
    private final Attachment f13267a;

    /* renamed from: b, reason: collision with root package name */
    private final Boolean f13268b;

    /* renamed from: c, reason: collision with root package name */
    private final zzay f13269c;

    /* renamed from: d, reason: collision with root package name */
    private final ResidentKeyRequirement f13270d;

    AuthenticatorSelectionCriteria(String str, Boolean bool, String str2, String str3) {
        Attachment l5;
        ResidentKeyRequirement residentKeyRequirement = null;
        if (str == null) {
            l5 = null;
        } else {
            try {
                l5 = Attachment.l(str);
            } catch (R3.n | Attachment.a | ResidentKeyRequirement.a e5) {
                throw new IllegalArgumentException(e5);
            }
        }
        this.f13267a = l5;
        this.f13268b = bool;
        this.f13269c = str2 == null ? null : zzay.l(str2);
        if (str3 != null) {
            residentKeyRequirement = ResidentKeyRequirement.l(str3);
        }
        this.f13270d = residentKeyRequirement;
    }

    public String I2() {
        Attachment attachment = this.f13267a;
        if (attachment == null) {
            return null;
        }
        return attachment.toString();
    }

    public Boolean J2() {
        return this.f13268b;
    }

    public String K2() {
        ResidentKeyRequirement residentKeyRequirement = this.f13270d;
        if (residentKeyRequirement == null) {
            return null;
        }
        return residentKeyRequirement.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorSelectionCriteria)) {
            return false;
        }
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) obj;
        return AbstractC2544i.a(this.f13267a, authenticatorSelectionCriteria.f13267a) && AbstractC2544i.a(this.f13268b, authenticatorSelectionCriteria.f13268b) && AbstractC2544i.a(this.f13269c, authenticatorSelectionCriteria.f13269c) && AbstractC2544i.a(this.f13270d, authenticatorSelectionCriteria.f13270d);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13267a, this.f13268b, this.f13269c, this.f13270d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.e(parcel, 3, J2(), false);
        zzay zzayVar = this.f13269c;
        A3.b.w(parcel, 4, zzayVar == null ? null : zzayVar.toString(), false);
        A3.b.w(parcel, 5, K2(), false);
        A3.b.b(parcel, a5);
    }
}
