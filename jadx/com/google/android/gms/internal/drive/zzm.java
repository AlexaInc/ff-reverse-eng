package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new W1();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f14138a;

    /* renamed from: b, reason: collision with root package name */
    private final MetadataBundle f14139b;

    /* renamed from: c, reason: collision with root package name */
    private final Contents f14140c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f14141d;

    /* renamed from: e, reason: collision with root package name */
    private final String f14142e;

    /* renamed from: f, reason: collision with root package name */
    private final int f14143f;

    /* renamed from: g, reason: collision with root package name */
    private final int f14144g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f14145h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f14146i;

    zzm(DriveId driveId, MetadataBundle metadataBundle, Contents contents, boolean z5, String str, int i5, int i6, boolean z6, boolean z7) {
        this.f14138a = driveId;
        this.f14139b = metadataBundle;
        this.f14140c = contents;
        this.f14141d = z5;
        this.f14142e = str;
        this.f14143f = i5;
        this.f14144g = i6;
        this.f14145h = z6;
        this.f14146i = z7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14138a, i5, false);
        A3.b.u(parcel, 3, this.f14139b, i5, false);
        A3.b.u(parcel, 4, this.f14140c, i5, false);
        A3.b.c(parcel, 5, this.f14141d);
        A3.b.w(parcel, 6, this.f14142e, false);
        A3.b.n(parcel, 7, this.f14143f);
        A3.b.n(parcel, 8, this.f14144g);
        A3.b.c(parcel, 9, this.f14145h);
        A3.b.c(parcel, 10, this.f14146i);
        A3.b.b(parcel, a5);
    }
}
