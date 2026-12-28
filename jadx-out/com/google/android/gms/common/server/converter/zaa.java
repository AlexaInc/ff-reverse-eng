package com.google.android.gms.common.server.converter;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zaa extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.server.converter.zaa> CREATOR = new com.google.android.gms.common.server.converter.a();

    /* renamed from: a, reason: collision with root package name */
    final int f16071a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.server.converter.StringToIntConverter f16072b;

    zaa(int i9, com.google.android.gms.common.server.converter.StringToIntConverter stringToIntConverter) {
        this.f16071a = i9;
        this.f16072b = stringToIntConverter;
    }

    public static com.google.android.gms.common.server.converter.zaa I2(com.google.android.gms.common.server.response.FastJsonResponse.a aVar) {
        if (aVar instanceof com.google.android.gms.common.server.converter.StringToIntConverter) {
            return new com.google.android.gms.common.server.converter.zaa((com.google.android.gms.common.server.converter.StringToIntConverter) aVar);
        }
        throw new java.lang.IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public final com.google.android.gms.common.server.response.FastJsonResponse.a J2() {
        com.google.android.gms.common.server.converter.StringToIntConverter stringToIntConverter = this.f16072b;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new java.lang.IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16071a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.u(parcel, 2, this.f16072b, i9, false);
        A3.b.b(parcel, a9);
    }

    private zaa(com.google.android.gms.common.server.converter.StringToIntConverter stringToIntConverter) {
        this.f16071a = 1;
        this.f16072b = stringToIntConverter;
    }
}
