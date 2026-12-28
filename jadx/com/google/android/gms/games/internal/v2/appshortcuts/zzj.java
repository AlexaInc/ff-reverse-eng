package com.google.android.gms.games.internal.v2.appshortcuts;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new g();

    /* renamed from: a, reason: collision with root package name */
    private final String f13607a;

    /* renamed from: b, reason: collision with root package name */
    private final PersistableBundle f13608b;

    /* renamed from: c, reason: collision with root package name */
    private final Boolean f13609c;

    /* renamed from: d, reason: collision with root package name */
    private final Boolean f13610d;

    zzj(String str, PersistableBundle persistableBundle, Boolean bool, Boolean bool2) {
        this.f13607a = str;
        this.f13608b = persistableBundle;
        this.f13609c = bool;
        this.f13610d = bool2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f13607a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.u(parcel, 2, this.f13608b, i5, false);
        A3.b.e(parcel, 3, this.f13609c, false);
        A3.b.e(parcel, 4, this.f13610d, false);
        A3.b.b(parcel, a5);
    }

    public final String zza() {
        return this.f13607a;
    }
}
