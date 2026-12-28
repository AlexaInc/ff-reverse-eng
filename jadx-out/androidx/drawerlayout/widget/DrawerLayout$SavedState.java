package androidx.drawerlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DrawerLayout$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator<androidx.drawerlayout.widget.DrawerLayout$SavedState> CREATOR = new androidx.drawerlayout.widget.DrawerLayout$SavedState.a();

    /* renamed from: c, reason: collision with root package name */
    int f9702c;

    /* renamed from: d, reason: collision with root package name */
    int f9703d;

    /* renamed from: e, reason: collision with root package name */
    int f9704e;

    /* renamed from: f, reason: collision with root package name */
    int f9705f;

    /* renamed from: g, reason: collision with root package name */
    int f9706g;

    class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.drawerlayout.widget.DrawerLayout$SavedState createFromParcel(android.os.Parcel parcel) {
            return new androidx.drawerlayout.widget.DrawerLayout$SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.drawerlayout.widget.DrawerLayout$SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            return new androidx.drawerlayout.widget.DrawerLayout$SavedState(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.drawerlayout.widget.DrawerLayout$SavedState[] newArray(int i9) {
            return new androidx.drawerlayout.widget.DrawerLayout$SavedState[i9];
        }
    }

    public DrawerLayout$SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9702c = 0;
        this.f9702c = parcel.readInt();
        this.f9703d = parcel.readInt();
        this.f9704e = parcel.readInt();
        this.f9705f = parcel.readInt();
        this.f9706g = parcel.readInt();
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f9702c);
        parcel.writeInt(this.f9703d);
        parcel.writeInt(this.f9704e);
        parcel.writeInt(this.f9705f);
        parcel.writeInt(this.f9706g);
    }
}
