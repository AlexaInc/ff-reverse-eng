package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.lang.reflect.Array;
import java.util.List;
import p4.p;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new p();

    /* renamed from: a, reason: collision with root package name */
    List f15603a;

    /* renamed from: b, reason: collision with root package name */
    long f15604b;

    /* renamed from: c, reason: collision with root package name */
    long f15605c;

    /* renamed from: d, reason: collision with root package name */
    int f15606d;

    /* renamed from: e, reason: collision with root package name */
    Bundle f15607e;

    public ActivityRecognitionResult(List list, long j5, long j6, int i5, Bundle bundle) {
        AbstractC2546k.b(list != null && list.size() > 0, "Must have at least 1 detected activity");
        AbstractC2546k.b(j5 > 0 && j6 > 0, "Must set times");
        this.f15603a = list;
        this.f15604b = j5;
        this.f15605c = j6;
        this.f15606d = i5;
        this.f15607e = bundle;
    }

    private static boolean I2(Bundle bundle, Bundle bundle2) {
        int length;
        if (bundle == null) {
            return bundle2 == null;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!I2(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = Array.getLength(obj)) == Array.getLength(obj2)) {
                        for (int i5 = 0; i5 < length; i5++) {
                            if (AbstractC2544i.a(Array.get(obj, i5), Array.get(obj2, i5))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
            if (this.f15604b == activityRecognitionResult.f15604b && this.f15605c == activityRecognitionResult.f15605c && this.f15606d == activityRecognitionResult.f15606d && AbstractC2544i.a(this.f15603a, activityRecognitionResult.f15603a) && I2(this.f15607e, activityRecognitionResult.f15607e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(Long.valueOf(this.f15604b), Long.valueOf(this.f15605c), Integer.valueOf(this.f15606d), this.f15603a, this.f15607e);
    }

    public String toString() {
        String valueOf = String.valueOf(this.f15603a);
        long j5 = this.f15604b;
        long j6 = this.f15605c;
        StringBuilder sb = new StringBuilder(valueOf.length() + 124);
        sb.append("ActivityRecognitionResult [probableActivities=");
        sb.append(valueOf);
        sb.append(", timeMillis=");
        sb.append(j5);
        sb.append(", elapsedRealtimeMillis=");
        sb.append(j6);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f15603a, false);
        A3.b.r(parcel, 2, this.f15604b);
        A3.b.r(parcel, 3, this.f15605c);
        A3.b.n(parcel, 4, this.f15606d);
        A3.b.f(parcel, 5, this.f15607e, false);
        A3.b.b(parcel, a5);
    }
}
