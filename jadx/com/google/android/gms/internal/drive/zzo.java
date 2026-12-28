package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new p2();

    /* renamed from: a, reason: collision with root package name */
    private final Contents f14147a;

    /* renamed from: b, reason: collision with root package name */
    private final Boolean f14148b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14149c;

    public zzo(Contents contents, Boolean bool, int i5) {
        this.f14147a = contents;
        this.f14148b = bool;
        this.f14149c = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14147a, i5, false);
        A3.b.e(parcel, 3, this.f14148b, false);
        A3.b.n(parcel, 4, this.f14149c);
        A3.b.b(parcel, a5);
    }
}
