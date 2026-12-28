package com.google.android.gms.games.video;

import A3.b;
import Z3.a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VideoCapabilities extends zzh {

    @NonNull
    public static final Parcelable.Creator<VideoCapabilities> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f13686a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13687b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13688c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean[] f13689d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean[] f13690e;

    public VideoCapabilities(boolean z5, boolean z6, boolean z7, boolean[] zArr, boolean[] zArr2) {
        this.f13686a = z5;
        this.f13687b = z6;
        this.f13688c = z7;
        this.f13689d = zArr;
        this.f13690e = zArr2;
    }

    public boolean[] I2() {
        return this.f13689d;
    }

    public boolean[] J2() {
        return this.f13690e;
    }

    public boolean K2() {
        return this.f13686a;
    }

    public boolean L2() {
        return this.f13687b;
    }

    public boolean M2() {
        return this.f13688c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof VideoCapabilities)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        VideoCapabilities videoCapabilities = (VideoCapabilities) obj;
        return AbstractC2544i.a(videoCapabilities.I2(), I2()) && AbstractC2544i.a(videoCapabilities.J2(), J2()) && AbstractC2544i.a(Boolean.valueOf(videoCapabilities.K2()), Boolean.valueOf(K2())) && AbstractC2544i.a(Boolean.valueOf(videoCapabilities.L2()), Boolean.valueOf(L2())) && AbstractC2544i.a(Boolean.valueOf(videoCapabilities.M2()), Boolean.valueOf(M2()));
    }

    public int hashCode() {
        return AbstractC2544i.b(I2(), J2(), Boolean.valueOf(K2()), Boolean.valueOf(L2()), Boolean.valueOf(M2()));
    }

    public String toString() {
        return AbstractC2544i.c(this).a("SupportedCaptureModes", I2()).a("SupportedQualityLevels", J2()).a("CameraSupported", Boolean.valueOf(K2())).a("MicSupported", Boolean.valueOf(L2())).a("StorageWriteSupported", Boolean.valueOf(M2())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.c(parcel, 1, K2());
        b.c(parcel, 2, L2());
        b.c(parcel, 3, M2());
        b.d(parcel, 4, I2(), false);
        b.d(parcel, 5, J2(), false);
        b.b(parcel, a5);
    }
}
