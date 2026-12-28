package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableBoolean extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableBoolean> CREATOR = new androidx.databinding.ObservableBoolean.a();
    static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9324b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableBoolean createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableBoolean(parcel.readInt() == 1);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableBoolean[] newArray(int i9) {
            return new androidx.databinding.ObservableBoolean[i9];
        }
    }

    public ObservableBoolean(boolean z9) {
        this.f9324b = z9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f9324b ? 1 : 0);
    }
}
