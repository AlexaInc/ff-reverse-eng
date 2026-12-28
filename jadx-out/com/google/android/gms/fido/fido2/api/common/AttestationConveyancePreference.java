package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum AttestationConveyancePreference implements android.os.Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");


    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference> CREATOR = new android.os.Parcelable.Creator() { // from class: com.google.android.gms.fido.fido2.api.common.l
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
            try {
                return com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference.l(parcel.readString());
            } catch (com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference.a e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object[] newArray(int i9) {
            return new com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference[i9];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16322a;

    public static class a extends java.lang.Exception {
        public a(java.lang.String str) {
            super(java.lang.String.format("Attestation conveyance preference %s not supported", str));
        }
    }

    AttestationConveyancePreference(java.lang.String str) {
        this.f16322a = str;
    }

    public static com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference l(java.lang.String str) {
        for (com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference attestationConveyancePreference : values()) {
            if (str.equals(attestationConveyancePreference.f16322a)) {
                return attestationConveyancePreference;
            }
        }
        throw new com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference.a(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.f16322a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f16322a);
    }
}
