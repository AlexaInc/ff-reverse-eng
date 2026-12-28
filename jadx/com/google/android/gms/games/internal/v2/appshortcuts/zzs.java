package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new o();

    /* renamed from: a, reason: collision with root package name */
    private final long f13611a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13612b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13613c;

    /* renamed from: d, reason: collision with root package name */
    private final ComponentName f13614d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13615e;

    zzs(long j5, String str, int i5, ComponentName componentName, String str2) {
        this.f13611a = j5;
        this.f13612b = str;
        this.f13613c = i5;
        this.f13614d = componentName;
        this.f13615e = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 1, this.f13611a);
        A3.b.w(parcel, 2, this.f13612b, false);
        A3.b.n(parcel, 3, this.f13613c);
        A3.b.u(parcel, 4, this.f13614d, i5, false);
        A3.b.w(parcel, 5, this.f13615e, false);
        A3.b.b(parcel, a5);
    }

    public final int zza() {
        return this.f13613c;
    }

    public final String zzb() {
        return this.f13615e;
    }
}
