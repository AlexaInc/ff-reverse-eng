package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import q3.C2298b;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BeginSignInResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<BeginSignInResult> CREATOR = new C2298b();

    /* renamed from: a, reason: collision with root package name */
    private final PendingIntent f12506a;

    public BeginSignInResult(PendingIntent pendingIntent) {
        this.f12506a = (PendingIntent) AbstractC2546k.l(pendingIntent);
    }

    public PendingIntent I2() {
        return this.f12506a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i5, false);
        A3.b.b(parcel, a5);
    }
}
