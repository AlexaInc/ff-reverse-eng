package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableByte extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableByte> CREATOR = new androidx.databinding.ObservableByte.a();
    static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private byte f9325b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableByte createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableByte(parcel.readByte());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableByte[] newArray(int i9) {
            return new androidx.databinding.ObservableByte[i9];
        }
    }

    public ObservableByte(byte b9) {
        this.f9325b = b9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeByte(this.f9325b);
    }
}
