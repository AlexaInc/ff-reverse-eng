package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzpc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpc> CREATOR = new G5();

    /* renamed from: a, reason: collision with root package name */
    public final List f16733a;

    zzpc(List list) {
        this.f16733a = list;
    }

    public static zzpc I2(r4.a0... a0VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(a0VarArr[0].a()));
        return new zzpc(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        List list = this.f16733a;
        int a5 = A3.b.a(parcel);
        A3.b.p(parcel, 1, list, false);
        A3.b.b(parcel, a5);
    }
}
