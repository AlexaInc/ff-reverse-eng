package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableFloat extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableFloat> CREATOR = new androidx.databinding.ObservableFloat.a();
    static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private float f9328b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableFloat createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableFloat(parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableFloat[] newArray(int i9) {
            return new androidx.databinding.ObservableFloat[i9];
        }
    }

    public ObservableFloat(float f9) {
        this.f9328b = f9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeFloat(this.f9328b);
    }
}
