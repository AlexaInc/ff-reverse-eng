package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum zzay implements android.os.Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");

    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzay> CREATOR = new android.os.Parcelable.Creator() { // from class: com.google.android.gms.fido.fido2.api.common.j
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
            try {
                return com.google.android.gms.fido.fido2.api.common.zzay.l(parcel.readString());
            } catch (R3.n e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object[] newArray(int i9) {
            return new com.google.android.gms.fido.fido2.api.common.zzay[i9];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16454a;

    zzay(java.lang.String str) {
        this.f16454a = str;
    }

    public static com.google.android.gms.fido.fido2.api.common.zzay l(java.lang.String str) {
        for (com.google.android.gms.fido.fido2.api.common.zzay zzayVar : values()) {
            if (str.equals(zzayVar.f16454a)) {
                return zzayVar;
            }
        }
        throw new R3.n(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
        return this.f16454a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f16454a);
    }
}
