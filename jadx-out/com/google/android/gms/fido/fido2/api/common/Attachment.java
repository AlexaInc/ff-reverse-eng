package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum Attachment implements android.os.Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");


    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.Attachment> CREATOR = new android.os.Parcelable.Creator() { // from class: com.google.android.gms.fido.fido2.api.common.b
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
            try {
                return com.google.android.gms.fido.fido2.api.common.Attachment.l(parcel.readString());
            } catch (com.google.android.gms.fido.fido2.api.common.Attachment.a e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ java.lang.Object[] newArray(int i9) {
            return new com.google.android.gms.fido.fido2.api.common.Attachment[i9];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16317a;

    public static class a extends java.lang.Exception {
        public a(java.lang.String str) {
            super(java.lang.String.format("Attachment %s not supported", str));
        }
    }

    Attachment(java.lang.String str) {
        this.f16317a = str;
    }

    public static com.google.android.gms.fido.fido2.api.common.Attachment l(java.lang.String str) {
        for (com.google.android.gms.fido.fido2.api.common.Attachment attachment : values()) {
            if (str.equals(attachment.f16317a)) {
                return attachment;
            }
        }
        throw new com.google.android.gms.fido.fido2.api.common.Attachment.a(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.f16317a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f16317a);
    }
}
