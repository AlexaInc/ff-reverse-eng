package androidx.customview.view;

@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbsSavedState implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Parcelable f9320a;

    /* renamed from: b, reason: collision with root package name */
    public static final androidx.customview.view.AbsSavedState f9319b = new androidx.customview.view.AbsSavedState() { // from class: androidx.customview.view.AbsSavedState.1
    };
    public static final android.os.Parcelable.Creator<androidx.customview.view.AbsSavedState> CREATOR = new androidx.customview.view.AbsSavedState.a();

    class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.customview.view.AbsSavedState createFromParcel(android.os.Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.customview.view.AbsSavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return androidx.customview.view.AbsSavedState.f9319b;
            }
            throw new java.lang.IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.customview.view.AbsSavedState[] newArray(int i9) {
            return new androidx.customview.view.AbsSavedState[i9];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final android.os.Parcelable i() {
        return this.f9320a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeParcelable(this.f9320a, i9);
    }

    private AbsSavedState() {
        this.f9320a = null;
    }

    protected AbsSavedState(android.os.Parcelable parcelable) {
        if (parcelable != null) {
            this.f9320a = parcelable == f9319b ? null : parcelable;
            return;
        }
        throw new java.lang.IllegalArgumentException("superState must not be null");
    }

    protected AbsSavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        android.os.Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f9320a = readParcelable == null ? f9319b : readParcelable;
    }
}
