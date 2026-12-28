package com.google.android.gms.drive;

import J3.b;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Contents extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Contents> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private final ParcelFileDescriptor f13079a;

    /* renamed from: b, reason: collision with root package name */
    final int f13080b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13081c;

    /* renamed from: d, reason: collision with root package name */
    private final DriveId f13082d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13083e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13084f;

    public Contents(ParcelFileDescriptor parcelFileDescriptor, int i5, int i6, DriveId driveId, boolean z5, String str) {
        this.f13079a = parcelFileDescriptor;
        this.f13080b = i5;
        this.f13081c = i6;
        this.f13082d = driveId;
        this.f13083e = z5;
        this.f13084f = str;
    }

    public final int I2() {
        return this.f13080b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f13079a, i5, false);
        A3.b.n(parcel, 3, this.f13080b);
        A3.b.n(parcel, 4, this.f13081c);
        A3.b.u(parcel, 5, this.f13082d, i5, false);
        A3.b.c(parcel, 7, this.f13083e);
        A3.b.w(parcel, 8, this.f13084f, false);
        A3.b.b(parcel, a5);
    }
}
