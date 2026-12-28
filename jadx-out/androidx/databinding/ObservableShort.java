package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableShort extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableShort> CREATOR = new androidx.databinding.ObservableShort.a();
    static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private short f9331b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableShort createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableShort((short) parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableShort[] newArray(int i9) {
            return new androidx.databinding.ObservableShort[i9];
        }
    }

    public ObservableShort(short s9) {
        this.f9331b = s9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f9331b);
    }
}
