package a;

import android.os.Parcel;
import android.os.Parcelable;
import c.C0594j0;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b1 implements Parcelable {
    public static final Parcelable.Creator<b1> CREATOR = new C0594j0();

    @SerializedName("failingUrl")
    public String failingUrl;

    @SerializedName("isMainFrame")
    public boolean isMainFrame;

    @SerializedName("reasonPhrase")
    public String reasonPhrase;

    @SerializedName("statusCode")
    public int statusCode;

    @SerializedName("timestamp")
    public long timestamp;

    @SerializedName("webViewId")
    public int webViewId;

    public b1(int i5, int i6, String str, String str2, boolean z5) {
        this.webViewId = i5;
        this.statusCode = i6;
        this.reasonPhrase = str == null ? "" : str;
        this.failingUrl = str2 == null ? "" : str2;
        this.isMainFrame = z5;
        this.timestamp = System.currentTimeMillis();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return String.format(Locale.getDefault(), "WebViewClientHttpError{webViewId=%d, statusCode=%d, reasonPhrase='%s', failingUrl='%s', isMainFrame=%s, timestamp=%d}", Integer.valueOf(this.webViewId), Integer.valueOf(this.statusCode), this.reasonPhrase, this.failingUrl, Boolean.valueOf(this.isMainFrame), Long.valueOf(this.timestamp));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.webViewId);
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.reasonPhrase);
        parcel.writeString(this.failingUrl);
        parcel.writeByte(this.isMainFrame ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.timestamp);
    }

    public b1(Parcel parcel) {
        this.webViewId = parcel.readInt();
        this.statusCode = parcel.readInt();
        this.reasonPhrase = parcel.readString();
        this.failingUrl = parcel.readString();
        this.isMainFrame = parcel.readByte() != 0;
        this.timestamp = parcel.readLong();
    }
}
