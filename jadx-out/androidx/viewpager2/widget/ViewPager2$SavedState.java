package androidx.viewpager2.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class ViewPager2$SavedState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator<androidx.viewpager2.widget.ViewPager2$SavedState> CREATOR = new androidx.viewpager2.widget.ViewPager2$SavedState.a();

    /* renamed from: a, reason: collision with root package name */
    int f11627a;

    /* renamed from: b, reason: collision with root package name */
    int f11628b;

    /* renamed from: c, reason: collision with root package name */
    android.os.Parcelable f11629c;

    static class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.viewpager2.widget.ViewPager2$SavedState createFromParcel(android.os.Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.viewpager2.widget.ViewPager2$SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            return android.os.Build.VERSION.SDK_INT >= 24 ? new androidx.viewpager2.widget.ViewPager2$SavedState(parcel, classLoader) : new androidx.viewpager2.widget.ViewPager2$SavedState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.viewpager2.widget.ViewPager2$SavedState[] newArray(int i9) {
            return new androidx.viewpager2.widget.ViewPager2$SavedState[i9];
        }
    }

    ViewPager2$SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        super(parcel, classLoader);
        i(parcel, classLoader);
    }

    private void i(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        this.f11627a = parcel.readInt();
        this.f11628b = parcel.readInt();
        this.f11629c = parcel.readParcelable(classLoader);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f11627a);
        parcel.writeInt(this.f11628b);
        parcel.writeParcelable(this.f11629c, i9);
    }

    ViewPager2$SavedState(android.os.Parcel parcel) {
        super(parcel);
        i(parcel, null);
    }
}
