package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GetPhoneNumberHintIntentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetPhoneNumberHintIntentRequest> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    private final int f12507a;

    GetPhoneNumberHintIntentRequest(int i5) {
        this.f12507a = i5;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GetPhoneNumberHintIntentRequest) {
            return AbstractC2544i.a(Integer.valueOf(this.f12507a), Integer.valueOf(((GetPhoneNumberHintIntentRequest) obj).f12507a));
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f12507a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12507a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.b(parcel, a5);
    }
}
