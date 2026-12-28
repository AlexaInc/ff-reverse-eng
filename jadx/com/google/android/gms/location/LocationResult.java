package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: a, reason: collision with root package name */
    private final List f15642a;

    /* renamed from: b, reason: collision with root package name */
    static final List f15641b = Collections.EMPTY_LIST;

    @NonNull
    public static final Parcelable.Creator<LocationResult> CREATOR = new d();

    LocationResult(List list) {
        this.f15642a = list;
    }

    public List I2() {
        return this.f15642a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (locationResult.f15642a.size() != this.f15642a.size()) {
            return false;
        }
        Iterator it = locationResult.f15642a.iterator();
        Iterator it2 = this.f15642a.iterator();
        while (it.hasNext()) {
            if (((Location) it2.next()).getTime() != ((Location) it.next()).getTime()) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Iterator it = this.f15642a.iterator();
        int i5 = 17;
        while (it.hasNext()) {
            long time = ((Location) it.next()).getTime();
            i5 = (i5 * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i5;
    }

    public String toString() {
        String valueOf = String.valueOf(this.f15642a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 27);
        sb.append("LocationResult[locations: ");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, I2(), false);
        A3.b.b(parcel, a5);
    }
}
