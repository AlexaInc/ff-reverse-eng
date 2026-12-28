package com.google.android.gms.common.moduleinstall;

import A3.b;
import D3.i;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new i();

    /* renamed from: a, reason: collision with root package name */
    private final int f12957a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12958b;

    /* renamed from: c, reason: collision with root package name */
    private final Long f12959c;

    /* renamed from: d, reason: collision with root package name */
    private final Long f12960d;

    /* renamed from: e, reason: collision with root package name */
    private final int f12961e;

    /* renamed from: f, reason: collision with root package name */
    private final a f12962f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final long f12963a;

        /* renamed from: b, reason: collision with root package name */
        private final long f12964b;

        a(long j5, long j6) {
            AbstractC2546k.o(j6);
            this.f12963a = j5;
            this.f12964b = j6;
        }
    }

    public ModuleInstallStatusUpdate(int i5, int i6, Long l5, Long l6, int i7) {
        this.f12957a = i5;
        this.f12958b = i6;
        this.f12959c = l5;
        this.f12960d = l6;
        this.f12961e = i7;
        this.f12962f = (l5 == null || l6 == null || l6.longValue() == 0) ? null : new a(l5.longValue(), l6.longValue());
    }

    public int I2() {
        return this.f12961e;
    }

    public int J2() {
        return this.f12958b;
    }

    public int K2() {
        return this.f12957a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 1, K2());
        b.n(parcel, 2, J2());
        b.s(parcel, 3, this.f12959c, false);
        b.s(parcel, 4, this.f12960d, false);
        b.n(parcel, 5, I2());
        b.b(parcel, a5);
    }
}
