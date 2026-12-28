package com.google.android.material.search;

/* loaded from: /home/user/ff_apk/classes.dex */
class SearchBar$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator<com.google.android.material.search.SearchBar$SavedState> CREATOR = new com.google.android.material.search.SearchBar$SavedState.a();

    /* renamed from: c, reason: collision with root package name */
    java.lang.String f20772c;

    class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.search.SearchBar$SavedState createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.search.SearchBar$SavedState(parcel);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.search.SearchBar$SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            return new com.google.android.material.search.SearchBar$SavedState(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.search.SearchBar$SavedState[] newArray(int i9) {
            return new com.google.android.material.search.SearchBar$SavedState[i9];
        }
    }

    public SearchBar$SavedState(android.os.Parcel parcel) {
        this(parcel, null);
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeString(this.f20772c);
    }

    public SearchBar$SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f20772c = parcel.readString();
    }
}
