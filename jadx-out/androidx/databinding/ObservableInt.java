package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableInt extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableInt> CREATOR = new androidx.databinding.ObservableInt.a();
    static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private int f9329b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableInt createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableInt(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableInt[] newArray(int i9) {
            return new androidx.databinding.ObservableInt[i9];
        }
    }

    public ObservableInt(int i9) {
        this.f9329b = i9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f9329b);
    }
}
