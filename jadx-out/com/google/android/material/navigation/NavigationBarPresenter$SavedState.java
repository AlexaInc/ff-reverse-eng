package com.google.android.material.navigation;

/* loaded from: /home/user/ff_apk/classes.dex */
class NavigationBarPresenter$SavedState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.navigation.NavigationBarPresenter$SavedState> CREATOR = new com.google.android.material.navigation.NavigationBarPresenter$SavedState.a();

    /* renamed from: a, reason: collision with root package name */
    int f20768a;

    /* renamed from: b, reason: collision with root package name */
    com.google.android.material.internal.ParcelableSparseArray f20769b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.navigation.NavigationBarPresenter$SavedState createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.navigation.NavigationBarPresenter$SavedState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.navigation.NavigationBarPresenter$SavedState[] newArray(int i9) {
            return new com.google.android.material.navigation.NavigationBarPresenter$SavedState[i9];
        }
    }

    NavigationBarPresenter$SavedState(android.os.Parcel parcel) {
        this.f20768a = parcel.readInt();
        this.f20769b = (com.google.android.material.internal.ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f20768a);
        parcel.writeParcelable(this.f20769b, 0);
    }
}
