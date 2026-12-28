package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new z3.v();

    /* renamed from: a, reason: collision with root package name */
    private final int f12841a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12842b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12843c;

    /* renamed from: d, reason: collision with root package name */
    private final long f12844d;

    /* renamed from: e, reason: collision with root package name */
    private final long f12845e;

    /* renamed from: f, reason: collision with root package name */
    private final String f12846f;

    /* renamed from: g, reason: collision with root package name */
    private final String f12847g;

    /* renamed from: h, reason: collision with root package name */
    private final int f12848h;

    /* renamed from: i, reason: collision with root package name */
    private final int f12849i;

    public MethodInvocation(int i5, int i6, int i7, long j5, long j6, String str, String str2, int i8, int i9) {
        this.f12841a = i5;
        this.f12842b = i6;
        this.f12843c = i7;
        this.f12844d = j5;
        this.f12845e = j6;
        this.f12846f = str;
        this.f12847g = str2;
        this.f12848h = i8;
        this.f12849i = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12841a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.n(parcel, 2, this.f12842b);
        A3.b.n(parcel, 3, this.f12843c);
        A3.b.r(parcel, 4, this.f12844d);
        A3.b.r(parcel, 5, this.f12845e);
        A3.b.w(parcel, 6, this.f12846f, false);
        A3.b.w(parcel, 7, this.f12847g, false);
        A3.b.n(parcel, 8, this.f12848h);
        A3.b.n(parcel, 9, this.f12849i);
        A3.b.b(parcel, a5);
    }
}
