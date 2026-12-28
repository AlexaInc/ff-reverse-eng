package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    final int f13011a;

    /* renamed from: b, reason: collision with root package name */
    final String f13012b;

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f13013c;

    zal(int i5, String str, ArrayList arrayList) {
        this.f13011a = i5;
        this.f13012b = str;
        this.f13013c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f13011a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.w(parcel, 2, this.f13012b, false);
        A3.b.A(parcel, 3, this.f13013c, false);
        A3.b.b(parcel, a5);
    }

    zal(String str, Map map) {
        ArrayList arrayList;
        this.f13011a = 1;
        this.f13012b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, (FastJsonResponse.Field) map.get(str2)));
            }
        }
        this.f13013c = arrayList;
    }
}
