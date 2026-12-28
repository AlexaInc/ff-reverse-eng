package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f12988a;

    /* renamed from: b, reason: collision with root package name */
    private final StringToIntConverter f12989b;

    zaa(int i5, StringToIntConverter stringToIntConverter) {
        this.f12988a = i5;
        this.f12989b = stringToIntConverter;
    }

    public static zaa I2(FastJsonResponse.a aVar) {
        if (aVar instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) aVar);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public final FastJsonResponse.a J2() {
        StringToIntConverter stringToIntConverter = this.f12989b;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12988a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.u(parcel, 2, this.f12989b, i5, false);
        A3.b.b(parcel, a5);
    }

    private zaa(StringToIntConverter stringToIntConverter) {
        this.f12988a = 1;
        this.f12989b = stringToIntConverter;
    }
}
