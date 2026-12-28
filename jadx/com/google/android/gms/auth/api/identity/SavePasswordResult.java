package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import q3.C2300d;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SavePasswordResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SavePasswordResult> CREATOR = new C2300d();

    /* renamed from: a, reason: collision with root package name */
    private final PendingIntent f12524a;

    public SavePasswordResult(PendingIntent pendingIntent) {
        this.f12524a = (PendingIntent) AbstractC2546k.l(pendingIntent);
    }

    public PendingIntent I2() {
        return this.f12524a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SavePasswordResult) {
            return AbstractC2544i.a(this.f12524a, ((SavePasswordResult) obj).f12524a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12524a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, I2(), i5, false);
        A3.b.b(parcel, a5);
    }
}
