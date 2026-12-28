package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum ErrorCode implements android.os.Parcelable {
    NOT_SUPPORTED_ERR(9),
    INVALID_STATE_ERR(11),
    SECURITY_ERR(18),
    NETWORK_ERR(19),
    ABORT_ERR(20),
    TIMEOUT_ERR(23),
    ENCODING_ERR(27),
    UNKNOWN_ERR(28),
    CONSTRAINT_ERR(29),
    DATA_ERR(30),
    NOT_ALLOWED_ERR(35),
    ATTESTATION_NOT_PRIVATE_ERR(36);


    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.ErrorCode> CREATOR = new android.os.Parcelable.Creator() { // from class: com.google.android.gms.fido.fido2.api.common.x
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
            try {
                return com.google.android.gms.fido.fido2.api.common.ErrorCode.m(parcel.readInt());
            } catch (com.google.android.gms.fido.fido2.api.common.ErrorCode.a e9) {
                throw new java.lang.IllegalArgumentException(e9);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object[] newArray(int i9) {
            return new com.google.android.gms.fido.fido2.api.common.ErrorCode[i9];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f16374a;

    public static class a extends java.lang.Exception {
        public a(int i9) {
            super(java.lang.String.format(java.util.Locale.US, "Error code %d is not supported", java.lang.Integer.valueOf(i9)));
        }
    }

    ErrorCode(int i9) {
        this.f16374a = i9;
    }

    public static com.google.android.gms.fido.fido2.api.common.ErrorCode m(int i9) {
        for (com.google.android.gms.fido.fido2.api.common.ErrorCode errorCode : values()) {
            if (i9 == errorCode.f16374a) {
                return errorCode;
            }
        }
        throw new com.google.android.gms.fido.fido2.api.common.ErrorCode.a(i9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int l() {
        return this.f16374a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f16374a);
    }
}
