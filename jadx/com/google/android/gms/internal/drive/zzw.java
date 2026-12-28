package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzw> CREATOR = new s2();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f14156a;

    /* renamed from: b, reason: collision with root package name */
    private final MetadataBundle f14157b;

    /* renamed from: c, reason: collision with root package name */
    private final Contents f14158c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f14159d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14160e;

    /* renamed from: f, reason: collision with root package name */
    private final String f14161f;

    /* renamed from: g, reason: collision with root package name */
    private final int f14162g;

    /* renamed from: h, reason: collision with root package name */
    private final int f14163h;

    zzw(DriveId driveId, MetadataBundle metadataBundle, Contents contents, int i5, boolean z5, String str, int i6, int i7) {
        if (contents != null && i7 != 0) {
            AbstractC2546k.b(contents.I2() == i7, "inconsistent contents reference");
        }
        if (i5 == 0 && contents == null && i7 == 0) {
            throw new IllegalArgumentException("Need a valid contents");
        }
        this.f14156a = (DriveId) AbstractC2546k.l(driveId);
        this.f14157b = (MetadataBundle) AbstractC2546k.l(metadataBundle);
        this.f14158c = contents;
        this.f14159d = Integer.valueOf(i5);
        this.f14161f = str;
        this.f14162g = i6;
        this.f14160e = z5;
        this.f14163h = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14156a, i5, false);
        A3.b.u(parcel, 3, this.f14157b, i5, false);
        A3.b.u(parcel, 4, this.f14158c, i5, false);
        A3.b.q(parcel, 5, this.f14159d, false);
        A3.b.c(parcel, 6, this.f14160e);
        A3.b.w(parcel, 7, this.f14161f, false);
        A3.b.n(parcel, 8, this.f14162g);
        A3.b.n(parcel, 9, this.f14163h);
        A3.b.b(parcel, a5);
    }
}
