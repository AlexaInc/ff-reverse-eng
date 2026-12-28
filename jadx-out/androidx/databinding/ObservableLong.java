package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ObservableLong extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.ObservableLong> CREATOR = new androidx.databinding.ObservableLong.a();
    static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private long f9330b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableLong createFromParcel(android.os.Parcel parcel) {
            return new androidx.databinding.ObservableLong(parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.databinding.ObservableLong[] newArray(int i9) {
            return new androidx.databinding.ObservableLong[i9];
        }
    }

    public ObservableLong(long j9) {
        this.f9330b = j9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeLong(this.f9330b);
    }
}
