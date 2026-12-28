package a;

/* renamed from: a.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0746e implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<a.C0746e> CREATOR = new c.C0955r0();

    @com.google.gson.annotations.SerializedName("callback")
    public java.lang.String callback;

    @com.google.gson.annotations.SerializedName("error")
    public java.lang.String error;

    @com.google.gson.annotations.SerializedName("id")
    public java.lang.String id;

    @com.google.gson.annotations.SerializedName("value")
    public java.lang.String value;

    public C0746e() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.id);
        parcel.writeString(this.callback);
        parcel.writeString(this.error);
        parcel.writeString(this.value);
    }

    public C0746e(android.os.Parcel parcel) {
        this.id = parcel.readString();
        this.callback = parcel.readString();
        this.error = parcel.readString();
        this.value = parcel.readString();
    }
}
