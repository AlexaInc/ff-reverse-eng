package com.google.android.material.navigation;

/* loaded from: /home/user/ff_apk/classes.dex */
public class NavigationView$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator<com.google.android.material.navigation.NavigationView$SavedState> CREATOR = new com.google.android.material.navigation.NavigationView$SavedState.a();

    /* renamed from: c, reason: collision with root package name */
    public android.os.Bundle f20771c;

    class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.navigation.NavigationView$SavedState createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.navigation.NavigationView$SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.navigation.NavigationView$SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            return new com.google.android.material.navigation.NavigationView$SavedState(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.navigation.NavigationView$SavedState[] newArray(int i9) {
            return new com.google.android.material.navigation.NavigationView$SavedState[i9];
        }
    }

    public NavigationView$SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f20771c = parcel.readBundle(classLoader);
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeBundle(this.f20771c);
    }
}
