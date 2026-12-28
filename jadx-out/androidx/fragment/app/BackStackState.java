package androidx.fragment.app;

@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
class BackStackState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.fragment.app.BackStackState> CREATOR = new androidx.fragment.app.BackStackState.a();

    /* renamed from: a, reason: collision with root package name */
    final java.util.List f9840a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.List f9841b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.fragment.app.BackStackState createFromParcel(android.os.Parcel parcel) {
            return new androidx.fragment.app.BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.fragment.app.BackStackState[] newArray(int i9) {
            return new androidx.fragment.app.BackStackState[i9];
        }
    }

    BackStackState(android.os.Parcel parcel) {
        this.f9840a = parcel.createStringArrayList();
        this.f9841b = parcel.createTypedArrayList(androidx.fragment.app.BackStackRecordState.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeStringList(this.f9840a);
        parcel.writeTypedList(this.f9841b);
    }
}
