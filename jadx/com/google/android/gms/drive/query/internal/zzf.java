package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new O3.b();

    /* renamed from: a, reason: collision with root package name */
    private final String f13166a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13167b;

    public zzf(String str, boolean z5) {
        this.f13166a = str;
        this.f13167b = z5;
    }

    public final String toString() {
        return String.format(Locale.US, "FieldWithSortOrder[%s %s]", this.f13166a, this.f13167b ? "ASC" : "DESC");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f13166a, false);
        A3.b.c(parcel, 2, this.f13167b);
        A3.b.b(parcel, a5);
    }
}
