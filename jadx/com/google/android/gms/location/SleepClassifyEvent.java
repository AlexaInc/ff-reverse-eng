package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SleepClassifyEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepClassifyEvent> CREATOR = new p4.l();

    /* renamed from: a, reason: collision with root package name */
    private final int f15655a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15656b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15657c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15658d;

    /* renamed from: e, reason: collision with root package name */
    private final int f15659e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15660f;

    /* renamed from: g, reason: collision with root package name */
    private final int f15661g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f15662h;

    /* renamed from: i, reason: collision with root package name */
    private final int f15663i;

    public SleepClassifyEvent(int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z5, int i12) {
        this.f15655a = i5;
        this.f15656b = i6;
        this.f15657c = i7;
        this.f15658d = i8;
        this.f15659e = i9;
        this.f15660f = i10;
        this.f15661g = i11;
        this.f15662h = z5;
        this.f15663i = i12;
    }

    public int I2() {
        return this.f15656b;
    }

    public int J2() {
        return this.f15658d;
    }

    public int K2() {
        return this.f15657c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepClassifyEvent)) {
            return false;
        }
        SleepClassifyEvent sleepClassifyEvent = (SleepClassifyEvent) obj;
        return this.f15655a == sleepClassifyEvent.f15655a && this.f15656b == sleepClassifyEvent.f15656b;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f15655a), Integer.valueOf(this.f15656b));
    }

    public String toString() {
        int i5 = this.f15655a;
        int i6 = this.f15656b;
        int i7 = this.f15657c;
        int i8 = this.f15658d;
        StringBuilder sb = new StringBuilder(65);
        sb.append(i5);
        sb.append(" Conf:");
        sb.append(i6);
        sb.append(" Motion:");
        sb.append(i7);
        sb.append(" Light:");
        sb.append(i8);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15655a);
        A3.b.n(parcel, 2, I2());
        A3.b.n(parcel, 3, K2());
        A3.b.n(parcel, 4, J2());
        A3.b.n(parcel, 5, this.f15659e);
        A3.b.n(parcel, 6, this.f15660f);
        A3.b.n(parcel, 7, this.f15661g);
        A3.b.c(parcel, 8, this.f15662h);
        A3.b.n(parcel, 9, this.f15663i);
        A3.b.b(parcel, a5);
    }
}
