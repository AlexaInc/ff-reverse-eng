package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public enum ProtocolVersion implements android.os.Parcelable {
    UNKNOWN("UNKNOWN"),
    V1("U2F_V1"),
    V2("U2F_V2");


    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.ProtocolVersion> CREATOR = new android.os.Parcelable.Creator() { // from class: com.google.android.gms.fido.u2f.api.common.f
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
            try {
                return com.google.android.gms.fido.u2f.api.common.ProtocolVersion.l(parcel.readString());
            } catch (com.google.android.gms.fido.u2f.api.common.ProtocolVersion.a e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object[] newArray(int i9) {
            return new com.google.android.gms.fido.u2f.api.common.ProtocolVersion[i9];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16496a;

    public static class a extends java.lang.Exception {
        public a(java.lang.String str) {
            super(java.lang.String.format("Protocol version %s not supported", str));
        }
    }

    ProtocolVersion(java.lang.String str) {
        this.f16496a = str;
    }

    public static com.google.android.gms.fido.u2f.api.common.ProtocolVersion l(java.lang.String str) {
        if (str == null) {
            return UNKNOWN;
        }
        for (com.google.android.gms.fido.u2f.api.common.ProtocolVersion protocolVersion : values()) {
            if (str.equals(protocolVersion.f16496a)) {
                return protocolVersion;
            }
        }
        throw new com.google.android.gms.fido.u2f.api.common.ProtocolVersion.a(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.f16496a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f16496a);
    }
}
