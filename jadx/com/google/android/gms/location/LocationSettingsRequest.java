package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    private final List f15643a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15644b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f15645c;

    /* renamed from: d, reason: collision with root package name */
    private zzbj f15646d;

    LocationSettingsRequest(List list, boolean z5, boolean z6, zzbj zzbjVar) {
        this.f15643a = list;
        this.f15644b = z5;
        this.f15645c = z6;
        this.f15646d = zzbjVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, DesugarCollections.unmodifiableList(this.f15643a), false);
        A3.b.c(parcel, 2, this.f15644b);
        A3.b.c(parcel, 3, this.f15645c);
        A3.b.u(parcel, 5, this.f15646d, i5, false);
        A3.b.b(parcel, a5);
    }
}
