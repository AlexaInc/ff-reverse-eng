package a;

/* renamed from: a.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0745c implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<a.C0745c> CREATOR = new c.C0946m0();

    @com.google.gson.annotations.SerializedName("callback")
    public java.lang.String callback;

    @com.google.gson.annotations.SerializedName("code")
    public java.lang.String code;

    @com.google.gson.annotations.SerializedName("id")
    public java.lang.String id;

    @com.google.gson.annotations.SerializedName("webViewId")
    public int webViewId;

    public C0745c() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.webViewId);
        parcel.writeString(this.code);
        parcel.writeString(this.callback);
        parcel.writeString(this.id);
    }

    public C0745c(android.os.Parcel parcel) {
        this.webViewId = parcel.readInt();
        this.code = parcel.readString();
        this.callback = parcel.readString();
        this.id = parcel.readString();
    }
}
