package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.a {

    @NonNull
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    final int f12985a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f12986b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final SparseArray f12987c = new SparseArray();

    StringToIntConverter(int i5, ArrayList arrayList) {
        this.f12985a = i5;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            zac zacVar = (zac) arrayList.get(i6);
            I2(zacVar.f12991b, zacVar.f12992c);
        }
    }

    public StringToIntConverter I2(String str, int i5) {
        this.f12986b.put(str, Integer.valueOf(i5));
        this.f12987c.put(i5, str);
        return this;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final /* bridge */ /* synthetic */ Object Y(Object obj) {
        String str = (String) this.f12987c.get(((Integer) obj).intValue());
        return (str == null && this.f12986b.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12985a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f12986b.keySet()) {
            arrayList.add(new zac(str, ((Integer) this.f12986b.get(str)).intValue()));
        }
        A3.b.A(parcel, 2, arrayList, false);
        A3.b.b(parcel, a5);
    }
}
