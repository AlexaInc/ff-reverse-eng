package a;

import android.os.Parcel;
import android.os.Parcelable;
import c.C0609r0;
import com.google.gson.annotations.SerializedName;

/* renamed from: a.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0431e implements Parcelable {
    public static final Parcelable.Creator<C0431e> CREATOR = new C0609r0();

    @SerializedName("callback")
    public String callback;

    @SerializedName("error")
    public String error;

    @SerializedName("id")
    public String id;

    @SerializedName("value")
    public String value;

    public C0431e() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.id);
        parcel.writeString(this.callback);
        parcel.writeString(this.error);
        parcel.writeString(this.value);
    }

    public C0431e(Parcel parcel) {
        this.id = parcel.readString();
        this.callback = parcel.readString();
        this.error = parcel.readString();
        this.value = parcel.readString();
    }
}
