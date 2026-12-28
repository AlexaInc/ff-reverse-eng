package a;

import android.os.Parcel;
import android.os.Parcelable;
import c.C0586f0;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Z0 implements Parcelable {
    public static final Parcelable.Creator<Z0> CREATOR = new C0586f0();

    @SerializedName("errorCode")
    public int errorCode;

    @SerializedName("errorMessage")
    public String errorMessage;

    @SerializedName("failingUrl")
    public String failingUrl;

    @SerializedName("isMainFrame")
    public boolean isMainFrame;

    @SerializedName("timestamp")
    public long timestamp;

    @SerializedName("webViewId")
    public int webViewId;

    public Z0(int i5, int i6, String str, String str2, boolean z5) {
        this.webViewId = i5;
        this.errorCode = i6;
        this.errorMessage = str == null ? "" : str;
        this.failingUrl = str2 == null ? "" : str2;
        this.isMainFrame = z5;
        this.timestamp = System.currentTimeMillis();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return String.format(Locale.getDefault(), "WebViewClientError{webViewId=%d, errorCode=%d, errorMessage='%s', failingUrl='%s', isMainFrame=%s, timestamp=%d}", Integer.valueOf(this.webViewId), Integer.valueOf(this.errorCode), this.errorMessage, this.failingUrl, Boolean.valueOf(this.isMainFrame), Long.valueOf(this.timestamp));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.webViewId);
        parcel.writeInt(this.errorCode);
        parcel.writeString(this.errorMessage);
        parcel.writeString(this.failingUrl);
        parcel.writeByte(this.isMainFrame ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.timestamp);
    }

    public Z0(Parcel parcel) {
        this.webViewId = parcel.readInt();
        this.errorCode = parcel.readInt();
        this.errorMessage = parcel.readString();
        this.failingUrl = parcel.readString();
        this.isMainFrame = parcel.readByte() != 0;
        this.timestamp = parcel.readLong();
    }
}
