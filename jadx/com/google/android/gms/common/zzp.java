package com.google.android.gms.common;

import P3.a;
import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new J();

    /* renamed from: a, reason: collision with root package name */
    private final String f13063a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13064b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13065c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f13066d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13067e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f13068f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f13069g;

    zzp(String str, boolean z5, boolean z6, IBinder iBinder, boolean z7, boolean z8, boolean z9) {
        this.f13063a = str;
        this.f13064b = z5;
        this.f13065c = z6;
        this.f13066d = (Context) P3.b.k(a.AbstractBinderC0038a.g(iBinder));
        this.f13067e = z7;
        this.f13068f = z8;
        this.f13069g = z9;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [P3.a, android.os.IBinder] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f13063a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.c(parcel, 2, this.f13064b);
        A3.b.c(parcel, 3, this.f13065c);
        A3.b.m(parcel, 4, P3.b.M1(this.f13066d), false);
        A3.b.c(parcel, 5, this.f13067e);
        A3.b.c(parcel, 6, this.f13068f);
        A3.b.c(parcel, 8, this.f13069g);
        A3.b.b(parcel, a5);
    }
}
