package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableChar extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableChar> CREATOR = new androidx.databinding.ObservableChar.a();
    static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private char f9326b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableChar createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableChar((char) parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableChar[] newArray(int i9) {
            return new androidx.databinding.ObservableChar[i9];
        }
    }

    public ObservableChar(char c9) {
        this.f9326b = c9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f9326b);
    }
}
