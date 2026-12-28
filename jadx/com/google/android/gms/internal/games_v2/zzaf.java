package com.google.android.gms.internal.games_v2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzaf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaf> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private final Intent f14167a;

    zzaf(Intent intent) {
        this.f14167a = intent;
    }

    public static zzaf I2(Intent intent) {
        return new zzaf(intent);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzaf) {
            return AbstractC2544i.a(this.f14167a, ((zzaf) obj).f14167a);
        }
        return false;
    }

    public final int hashCode() {
        Intent intent = this.f14167a;
        if (intent != null) {
            return intent.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("resultData", this.f14167a).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        Intent intent = this.f14167a;
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, intent, i5, false);
        A3.b.b(parcel, a5);
    }
}
