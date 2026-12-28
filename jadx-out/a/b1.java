package a;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b1 implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<a.b1> CREATOR = new c.C0940j0();

    @com.google.gson.annotations.SerializedName("failingUrl")
    public java.lang.String failingUrl;

    @com.google.gson.annotations.SerializedName("isMainFrame")
    public boolean isMainFrame;

    @com.google.gson.annotations.SerializedName("reasonPhrase")
    public java.lang.String reasonPhrase;

    @com.google.gson.annotations.SerializedName("statusCode")
    public int statusCode;

    @com.google.gson.annotations.SerializedName("timestamp")
    public long timestamp;

    @com.google.gson.annotations.SerializedName("webViewId")
    public int webViewId;

    public b1(int i9, int i10, java.lang.String str, java.lang.String str2, boolean z9) {
        this.webViewId = i9;
        this.statusCode = i10;
        this.reasonPhrase = str == null ? "" : str;
        this.failingUrl = str2 == null ? "" : str2;
        this.isMainFrame = z9;
        this.timestamp = java.lang.System.currentTimeMillis();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.getDefault(), "WebViewClientHttpError{webViewId=%d, statusCode=%d, reasonPhrase='%s', failingUrl='%s', isMainFrame=%s, timestamp=%d}", java.lang.Integer.valueOf(this.webViewId), java.lang.Integer.valueOf(this.statusCode), this.reasonPhrase, this.failingUrl, java.lang.Boolean.valueOf(this.isMainFrame), java.lang.Long.valueOf(this.timestamp));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.webViewId);
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.reasonPhrase);
        parcel.writeString(this.failingUrl);
        parcel.writeByte(this.isMainFrame ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.timestamp);
    }

    public b1(android.os.Parcel parcel) {
        this.webViewId = parcel.readInt();
        this.statusCode = parcel.readInt();
        this.reasonPhrase = parcel.readString();
        this.failingUrl = parcel.readString();
        this.isMainFrame = parcel.readByte() != 0;
        this.timestamp = parcel.readLong();
    }
}
