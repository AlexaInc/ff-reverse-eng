package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.zza;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzff extends com.google.android.gms.drive.zzu {
    public static final Parcelable.Creator<zzff> CREATOR = new C0861l();

    /* renamed from: b, reason: collision with root package name */
    private final DataHolder f14074b;

    /* renamed from: c, reason: collision with root package name */
    private final List f14075c;

    /* renamed from: d, reason: collision with root package name */
    private final zza f14076d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14077e;

    public zzff(DataHolder dataHolder, List list, zza zzaVar, boolean z5) {
        this.f14074b = dataHolder;
        this.f14075c = list;
        this.f14076d = zzaVar;
        this.f14077e = z5;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void I2(Parcel parcel, int i5) {
        int i6 = i5 | 1;
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14074b, i6, false);
        A3.b.A(parcel, 3, this.f14075c, false);
        A3.b.u(parcel, 4, this.f14076d, i6, false);
        A3.b.c(parcel, 5, this.f14077e);
        A3.b.b(parcel, a5);
    }
}
