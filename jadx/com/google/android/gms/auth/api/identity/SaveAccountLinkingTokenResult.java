package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import q3.C2299c;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SaveAccountLinkingTokenResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SaveAccountLinkingTokenResult> CREATOR = new C2299c();

    /* renamed from: a, reason: collision with root package name */
    private final PendingIntent f12520a;

    public SaveAccountLinkingTokenResult(PendingIntent pendingIntent) {
        this.f12520a = pendingIntent;
    }

    public PendingIntent I2() {
        return this.f12520a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SaveAccountLinkingTokenResult) {
            return AbstractC2544i.a(this.f12520a, ((SaveAccountLinkingTokenResult) obj).f12520a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12520a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i5, false);
        A3.b.b(parcel, a5);
    }
}
