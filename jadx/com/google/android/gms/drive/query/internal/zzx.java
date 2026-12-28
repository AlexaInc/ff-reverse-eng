package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzx> CREATOR = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final zzx f13176b = new zzx("=");

    /* renamed from: c, reason: collision with root package name */
    public static final zzx f13177c = new zzx("<");

    /* renamed from: d, reason: collision with root package name */
    public static final zzx f13178d = new zzx("<=");

    /* renamed from: e, reason: collision with root package name */
    public static final zzx f13179e = new zzx(">");

    /* renamed from: f, reason: collision with root package name */
    public static final zzx f13180f = new zzx(">=");

    /* renamed from: g, reason: collision with root package name */
    public static final zzx f13181g = new zzx("and");

    /* renamed from: h, reason: collision with root package name */
    public static final zzx f13182h = new zzx("or");

    /* renamed from: i, reason: collision with root package name */
    private static final zzx f13183i = new zzx("not");

    /* renamed from: j, reason: collision with root package name */
    public static final zzx f13184j = new zzx("contains");

    /* renamed from: a, reason: collision with root package name */
    private final String f13185a;

    zzx(String str) {
        this.f13185a = str;
    }

    public final String I2() {
        return this.f13185a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzx.class != obj.getClass()) {
            return false;
        }
        zzx zzxVar = (zzx) obj;
        String str = this.f13185a;
        if (str == null) {
            if (zzxVar.f13185a != null) {
                return false;
            }
        } else if (!str.equals(zzxVar.f13185a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f13185a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f13185a, false);
        A3.b.b(parcel, a5);
    }
}
