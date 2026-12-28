package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableDouble extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableDouble> CREATOR = new androidx.databinding.ObservableDouble.a();
    static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private double f9327b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableDouble createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableDouble(parcel.readDouble());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableDouble[] newArray(int i9) {
            return new androidx.databinding.ObservableDouble[i9];
        }
    }

    public ObservableDouble(double d9) {
        this.f9327b = d9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeDouble(this.f9327b);
    }
}
