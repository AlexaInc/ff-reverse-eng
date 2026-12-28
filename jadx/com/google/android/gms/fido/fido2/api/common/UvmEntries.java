package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.HashSet;
import java.util.List;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class UvmEntries extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UvmEntries> CREATOR = new k();

    /* renamed from: a, reason: collision with root package name */
    private final List f13359a;

    UvmEntries(List list) {
        this.f13359a = list;
    }

    public List I2() {
        return this.f13359a;
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof UvmEntries)) {
            return false;
        }
        UvmEntries uvmEntries = (UvmEntries) obj;
        List list2 = this.f13359a;
        if (list2 == null && uvmEntries.f13359a == null) {
            return true;
        }
        return list2 != null && (list = uvmEntries.f13359a) != null && list2.containsAll(list) && uvmEntries.f13359a.containsAll(this.f13359a);
    }

    public int hashCode() {
        return AbstractC2544i.b(new HashSet(this.f13359a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, I2(), false);
        A3.b.b(parcel, a5);
    }
}
