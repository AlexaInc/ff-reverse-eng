package a;

import android.os.Parcel;
import android.os.Parcelable;
import c.C0600m0;
import com.google.gson.annotations.SerializedName;

/* renamed from: a.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0430c implements Parcelable {
    public static final Parcelable.Creator<C0430c> CREATOR = new C0600m0();

    @SerializedName("callback")
    public String callback;

    @SerializedName("code")
    public String code;

    @SerializedName("id")
    public String id;

    @SerializedName("webViewId")
    public int webViewId;

    public C0430c() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.webViewId);
        parcel.writeString(this.code);
        parcel.writeString(this.callback);
        parcel.writeString(this.id);
    }

    public C0430c(Parcel parcel) {
        this.webViewId = parcel.readInt();
        this.code = parcel.readString();
        this.callback = parcel.readString();
        this.id = parcel.readString();
    }
}
