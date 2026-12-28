package com.dts.freefireth;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FFStringParcelable implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.dts.freefireth.FFStringParcelable> CREATOR = new android.os.Parcelable.Creator<com.dts.freefireth.FFStringParcelable>() { // from class: com.dts.freefireth.FFStringParcelable.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.dts.freefireth.FFStringParcelable createFromParcel(android.os.Parcel parcel) {
            return new com.dts.freefireth.FFStringParcelable(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.dts.freefireth.FFStringParcelable[] newArray(int i9) {
            return new com.dts.freefireth.FFStringParcelable[i9];
        }
    };
    private java.lang.String _Data;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this._Data);
    }

    public FFStringParcelable(java.lang.String str) {
        this._Data = str;
    }

    private FFStringParcelable(android.os.Parcel parcel) {
        this._Data = parcel.readString();
    }
}
