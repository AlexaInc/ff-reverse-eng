package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableParcelable<T extends android.os.Parcelable> extends androidx.databinding.h implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableParcelable> CREATOR = new androidx.databinding.ObservableParcelable.a();
    static final long serialVersionUID = 1;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableParcelable createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableParcelable(parcel.readParcelable(getClass().getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableParcelable[] newArray(int i9) {
            return new androidx.databinding.ObservableParcelable[i9];
        }
    }

    public ObservableParcelable(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeParcelable((android.os.Parcelable) n(), 0);
    }
}
