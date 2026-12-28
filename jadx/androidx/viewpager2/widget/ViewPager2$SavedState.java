package androidx.viewpager2.widget;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class ViewPager2$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<ViewPager2$SavedState> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    int f8661a;

    /* renamed from: b, reason: collision with root package name */
    int f8662b;

    /* renamed from: c, reason: collision with root package name */
    Parcelable f8663c;

    static class a implements Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ViewPager2$SavedState createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ViewPager2$SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return Build.VERSION.SDK_INT >= 24 ? new ViewPager2$SavedState(parcel, classLoader) : new ViewPager2$SavedState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ViewPager2$SavedState[] newArray(int i5) {
            return new ViewPager2$SavedState[i5];
        }
    }

    ViewPager2$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        i(parcel, classLoader);
    }

    private void i(Parcel parcel, ClassLoader classLoader) {
        this.f8661a = parcel.readInt();
        this.f8662b = parcel.readInt();
        this.f8663c = parcel.readParcelable(classLoader);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        super.writeToParcel(parcel, i5);
        parcel.writeInt(this.f8661a);
        parcel.writeInt(this.f8662b);
        parcel.writeParcelable(this.f8663c, i5);
    }

    ViewPager2$SavedState(Parcel parcel) {
        super(parcel);
        i(parcel, null);
    }
}
