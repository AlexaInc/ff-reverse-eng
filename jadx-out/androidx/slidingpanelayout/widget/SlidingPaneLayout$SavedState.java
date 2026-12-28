package androidx.slidingpanelayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class SlidingPaneLayout$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator<androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState> CREATOR = new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState.a();

    /* renamed from: c, reason: collision with root package name */
    boolean f11267c;

    /* renamed from: d, reason: collision with root package name */
    int f11268d;

    class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState createFromParcel(android.os.Parcel parcel) {
            return new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            return new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState[] newArray(int i9) {
            return new androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState[i9];
        }
    }

    SlidingPaneLayout$SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f11267c = parcel.readInt() != 0;
        this.f11268d = parcel.readInt();
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f11267c ? 1 : 0);
        parcel.writeInt(this.f11268d);
    }
}
