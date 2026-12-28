package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SavePasswordRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = new j();

    /* renamed from: a, reason: collision with root package name */
    private final SignInPassword f12521a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12522b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12523c;

    SavePasswordRequest(SignInPassword signInPassword, String str, int i5) {
        this.f12521a = (SignInPassword) AbstractC2546k.l(signInPassword);
        this.f12522b = str;
        this.f12523c = i5;
    }

    public SignInPassword I2() {
        return this.f12521a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return AbstractC2544i.a(this.f12521a, savePasswordRequest.f12521a) && AbstractC2544i.a(this.f12522b, savePasswordRequest.f12522b) && this.f12523c == savePasswordRequest.f12523c;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12521a, this.f12522b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i5, false);
        A3.b.w(parcel, 2, this.f12522b, false);
        A3.b.n(parcel, 3, this.f12523c);
        A3.b.b(parcel, a5);
    }
}
