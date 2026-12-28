package com.google.android.gms.fido.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum Transport implements com.google.android.gms.common.internal.ReflectedParcelable {
    BLUETOOTH_CLASSIC("bt"),
    BLUETOOTH_LOW_ENERGY("ble"),
    NFC("nfc"),
    USB("usb"),
    INTERNAL("internal"),
    HYBRID("cable");


    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.common.Transport> CREATOR = new android.os.Parcelable.Creator() { // from class: com.google.android.gms.fido.common.a
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
            try {
                return com.google.android.gms.fido.common.Transport.l(parcel.readString());
            } catch (com.google.android.gms.fido.common.Transport.a e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object[] newArray(int i9) {
            return new com.google.android.gms.fido.common.Transport[i9];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16313a;

    public static class a extends java.lang.Exception {
        public a(java.lang.String str) {
            super(str);
        }
    }

    Transport(java.lang.String str) {
        this.f16313a = str;
    }

    public static com.google.android.gms.fido.common.Transport l(java.lang.String str) {
        for (com.google.android.gms.fido.common.Transport transport : values()) {
            if (str.equals(transport.f16313a)) {
                return transport;
            }
        }
        if (str.equals("hybrid")) {
            return HYBRID;
        }
        throw new com.google.android.gms.fido.common.Transport.a(java.lang.String.format("Transport %s not supported", str));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.f16313a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f16313a);
    }
}
