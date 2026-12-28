package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ChangeEvent extends AbstractSafeParcelable implements ResourceEvent {
    public static final Parcelable.Creator<ChangeEvent> CREATOR = new K3.a();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f13103a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13104b;

    public ChangeEvent(DriveId driveId, int i5) {
        this.f13103a = driveId;
        this.f13104b = i5;
    }

    public final String toString() {
        return String.format(Locale.US, "ChangeEvent [id=%s,changeFlags=%x]", this.f13103a, Integer.valueOf(this.f13104b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f13103a, i5, false);
        A3.b.n(parcel, 3, this.f13104b);
        A3.b.b(parcel, a5);
    }
}
