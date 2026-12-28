package com.google.android.material.navigation;

/* loaded from: /home/user/ff_apk/classes.dex */
class NavigationBarView$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator<com.google.android.material.navigation.NavigationBarView$SavedState> CREATOR = new com.google.android.material.navigation.NavigationBarView$SavedState.a();

    /* renamed from: c, reason: collision with root package name */
    android.os.Bundle f20770c;

    class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.navigation.NavigationBarView$SavedState createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.navigation.NavigationBarView$SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.navigation.NavigationBarView$SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            return new com.google.android.material.navigation.NavigationBarView$SavedState(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.navigation.NavigationBarView$SavedState[] newArray(int i9) {
            return new com.google.android.material.navigation.NavigationBarView$SavedState[i9];
        }
    }

    public NavigationBarView$SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        super(parcel, classLoader);
        l(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
    }

    private void l(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        this.f20770c = parcel.readBundle(classLoader);
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeBundle(this.f20770c);
    }
}
