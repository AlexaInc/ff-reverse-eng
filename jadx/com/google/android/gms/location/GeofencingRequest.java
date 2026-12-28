package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GeofencingRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f15623a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15624b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15625c;

    /* renamed from: d, reason: collision with root package name */
    private final String f15626d;

    GeofencingRequest(List list, int i5, String str, String str2) {
        this.f15623a = list;
        this.f15624b = i5;
        this.f15625c = str;
        this.f15626d = str2;
    }

    public int I2() {
        return this.f15624b;
    }

    public String toString() {
        return "GeofencingRequest[geofences=" + this.f15623a + ", initialTrigger=" + this.f15624b + ", tag=" + this.f15625c + ", attributionTag=" + this.f15626d + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f15623a, false);
        A3.b.n(parcel, 2, I2());
        A3.b.w(parcel, 3, this.f15625c, false);
        A3.b.w(parcel, 4, this.f15626d, false);
        A3.b.b(parcel, a5);
    }
}
