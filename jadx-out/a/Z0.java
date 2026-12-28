package a;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Z0 implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<a.Z0> CREATOR = new c.C0932f0();

    @com.google.gson.annotations.SerializedName("errorCode")
    public int errorCode;

    @com.google.gson.annotations.SerializedName("errorMessage")
    public java.lang.String errorMessage;

    @com.google.gson.annotations.SerializedName("failingUrl")
    public java.lang.String failingUrl;

    @com.google.gson.annotations.SerializedName("isMainFrame")
    public boolean isMainFrame;

    @com.google.gson.annotations.SerializedName("timestamp")
    public long timestamp;

    @com.google.gson.annotations.SerializedName("webViewId")
    public int webViewId;

    public Z0(int i9, int i10, java.lang.String str, java.lang.String str2, boolean z9) {
        this.webViewId = i9;
        this.errorCode = i10;
        this.errorMessage = str == null ? "" : str;
        this.failingUrl = str2 == null ? "" : str2;
        this.isMainFrame = z9;
        this.timestamp = java.lang.System.currentTimeMillis();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.getDefault(), "WebViewClientError{webViewId=%d, errorCode=%d, errorMessage='%s', failingUrl='%s', isMainFrame=%s, timestamp=%d}", java.lang.Integer.valueOf(this.webViewId), java.lang.Integer.valueOf(this.errorCode), this.errorMessage, this.failingUrl, java.lang.Boolean.valueOf(this.isMainFrame), java.lang.Long.valueOf(this.timestamp));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.webViewId);
        parcel.writeInt(this.errorCode);
        parcel.writeString(this.errorMessage);
        parcel.writeString(this.failingUrl);
        parcel.writeByte(this.isMainFrame ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.timestamp);
    }

    public Z0(android.os.Parcel parcel) {
        this.webViewId = parcel.readInt();
        this.errorCode = parcel.readInt();
        this.errorMessage = parcel.readString();
        this.failingUrl = parcel.readString();
        this.isMainFrame = parcel.readByte() != 0;
        this.timestamp = parcel.readLong();
    }
}
