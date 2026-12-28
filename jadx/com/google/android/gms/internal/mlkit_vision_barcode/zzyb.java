package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.Q9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzyb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyb> CREATOR = new Q9();

    /* renamed from: a, reason: collision with root package name */
    private final int f15116a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15117b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15118c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f15119d;

    /* renamed from: e, reason: collision with root package name */
    private final Point[] f15120e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15121f;

    /* renamed from: g, reason: collision with root package name */
    private final zzxu f15122g;

    /* renamed from: h, reason: collision with root package name */
    private final zzxx f15123h;

    /* renamed from: i, reason: collision with root package name */
    private final zzxy f15124i;

    /* renamed from: j, reason: collision with root package name */
    private final zzya f15125j;

    /* renamed from: k, reason: collision with root package name */
    private final zzxz f15126k;

    /* renamed from: l, reason: collision with root package name */
    private final zzxv f15127l;

    /* renamed from: v, reason: collision with root package name */
    private final zzxr f15128v;

    /* renamed from: w, reason: collision with root package name */
    private final zzxs f15129w;

    /* renamed from: x, reason: collision with root package name */
    private final zzxt f15130x;

    public zzyb(int i5, String str, String str2, byte[] bArr, Point[] pointArr, int i6, zzxu zzxuVar, zzxx zzxxVar, zzxy zzxyVar, zzya zzyaVar, zzxz zzxzVar, zzxv zzxvVar, zzxr zzxrVar, zzxs zzxsVar, zzxt zzxtVar) {
        this.f15116a = i5;
        this.f15117b = str;
        this.f15118c = str2;
        this.f15119d = bArr;
        this.f15120e = pointArr;
        this.f15121f = i6;
        this.f15122g = zzxuVar;
        this.f15123h = zzxxVar;
        this.f15124i = zzxyVar;
        this.f15125j = zzyaVar;
        this.f15126k = zzxzVar;
        this.f15127l = zzxvVar;
        this.f15128v = zzxrVar;
        this.f15129w = zzxsVar;
        this.f15130x = zzxtVar;
    }

    public final String I2() {
        return this.f15118c;
    }

    public final Point[] J2() {
        return this.f15120e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 1, this.f15116a);
        b.w(parcel, 2, this.f15117b, false);
        b.w(parcel, 3, this.f15118c, false);
        b.g(parcel, 4, this.f15119d, false);
        b.z(parcel, 5, this.f15120e, i5, false);
        b.n(parcel, 6, this.f15121f);
        b.u(parcel, 7, this.f15122g, i5, false);
        b.u(parcel, 8, this.f15123h, i5, false);
        b.u(parcel, 9, this.f15124i, i5, false);
        b.u(parcel, 10, this.f15125j, i5, false);
        b.u(parcel, 11, this.f15126k, i5, false);
        b.u(parcel, 12, this.f15127l, i5, false);
        b.u(parcel, 13, this.f15128v, i5, false);
        b.u(parcel, 14, this.f15129w, i5, false);
        b.u(parcel, 15, this.f15130x, i5, false);
        b.b(parcel, a5);
    }

    public final int zza() {
        return this.f15116a;
    }

    public final int zzb() {
        return this.f15121f;
    }
}
