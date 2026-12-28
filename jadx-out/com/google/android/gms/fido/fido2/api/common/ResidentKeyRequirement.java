package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum ResidentKeyRequirement implements android.os.Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");


    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement> CREATOR = new android.os.Parcelable.Creator() { // from class: com.google.android.gms.fido.fido2.api.common.g
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
            java.lang.String readString = parcel.readString();
            if (readString == null) {
                readString = "";
            }
            try {
                return com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement.l(readString);
            } catch (com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement.a e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object[] newArray(int i9) {
            return new com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement[i9];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16431a;

    public static class a extends java.lang.Exception {
        public a(java.lang.String str) {
            super(java.lang.String.format("Resident key requirement %s not supported", str));
        }
    }

    ResidentKeyRequirement(java.lang.String str) {
        this.f16431a = str;
    }

    public static com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement l(java.lang.String str) {
        for (com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement residentKeyRequirement : values()) {
            if (str.equals(residentKeyRequirement.f16431a)) {
                return residentKeyRequirement;
            }
        }
        throw new com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement.a(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.f16431a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f16431a);
    }
}
