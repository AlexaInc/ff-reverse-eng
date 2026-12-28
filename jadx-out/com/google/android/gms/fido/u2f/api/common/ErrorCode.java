package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public enum ErrorCode implements android.os.Parcelable {
    OK(0),
    OTHER_ERROR(1),
    BAD_REQUEST(2),
    CONFIGURATION_UNSUPPORTED(3),
    DEVICE_INELIGIBLE(4),
    TIMEOUT(5);


    /* renamed from: a, reason: collision with root package name */
    private final int f16485a;

    /* renamed from: h, reason: collision with root package name */
    private static final java.lang.String f16483h = com.google.android.gms.fido.u2f.api.common.ErrorCode.class.getSimpleName();

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.ErrorCode> CREATOR = new android.os.Parcelable.Creator() { // from class: com.google.android.gms.fido.u2f.api.common.c
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
            return com.google.android.gms.fido.u2f.api.common.ErrorCode.m(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object[] newArray(int i9) {
            return new com.google.android.gms.fido.u2f.api.common.ErrorCode[i9];
        }
    };

    ErrorCode(int i9) {
        this.f16485a = i9;
    }

    public static com.google.android.gms.fido.u2f.api.common.ErrorCode m(int i9) {
        for (com.google.android.gms.fido.u2f.api.common.ErrorCode errorCode : values()) {
            if (i9 == errorCode.f16485a) {
                return errorCode;
            }
        }
        return OTHER_ERROR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int l() {
        return this.f16485a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f16485a);
    }
}
