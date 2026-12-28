package androidx.drawerlayout.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DrawerLayout$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<DrawerLayout$SavedState> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    int f6736c;

    /* renamed from: d, reason: collision with root package name */
    int f6737d;

    /* renamed from: e, reason: collision with root package name */
    int f6738e;

    /* renamed from: f, reason: collision with root package name */
    int f6739f;

    /* renamed from: g, reason: collision with root package name */
    int f6740g;

    class a implements Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrawerLayout$SavedState createFromParcel(Parcel parcel) {
            return new DrawerLayout$SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrawerLayout$SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new DrawerLayout$SavedState(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DrawerLayout$SavedState[] newArray(int i5) {
            return new DrawerLayout$SavedState[i5];
        }
    }

    public DrawerLayout$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6736c = 0;
        this.f6736c = parcel.readInt();
        this.f6737d = parcel.readInt();
        this.f6738e = parcel.readInt();
        this.f6739f = parcel.readInt();
        this.f6740g = parcel.readInt();
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        super.writeToParcel(parcel, i5);
        parcel.writeInt(this.f6736c);
        parcel.writeInt(this.f6737d);
        parcel.writeInt(this.f6738e);
        parcel.writeInt(this.f6739f);
        parcel.writeInt(this.f6740g);
    }
}
