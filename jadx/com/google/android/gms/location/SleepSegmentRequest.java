package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import p4.n;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SleepSegmentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentRequest> CREATOR = new n();

    /* renamed from: a, reason: collision with root package name */
    private final List f15669a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15670b;

    public SleepSegmentRequest(List list, int i5) {
        this.f15669a = list;
        this.f15670b = i5;
    }

    public int I2() {
        return this.f15670b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepSegmentRequest)) {
            return false;
        }
        SleepSegmentRequest sleepSegmentRequest = (SleepSegmentRequest) obj;
        return AbstractC2544i.a(this.f15669a, sleepSegmentRequest.f15669a) && this.f15670b == sleepSegmentRequest.f15670b;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f15669a, Integer.valueOf(this.f15670b));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f15669a, false);
        A3.b.n(parcel, 2, I2());
        A3.b.b(parcel, a5);
    }
}
