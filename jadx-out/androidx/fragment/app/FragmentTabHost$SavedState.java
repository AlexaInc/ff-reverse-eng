package androidx.fragment.app;

/* loaded from: /home/user/ff_apk/classes.dex */
class FragmentTabHost$SavedState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator<androidx.fragment.app.FragmentTabHost$SavedState> CREATOR = new androidx.fragment.app.FragmentTabHost$SavedState.a();

    /* renamed from: a, reason: collision with root package name */
    java.lang.String f10063a;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.fragment.app.FragmentTabHost$SavedState createFromParcel(android.os.Parcel parcel) {
            return new androidx.fragment.app.FragmentTabHost$SavedState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.fragment.app.FragmentTabHost$SavedState[] newArray(int i9) {
            return new androidx.fragment.app.FragmentTabHost$SavedState[i9];
        }
    }

    FragmentTabHost$SavedState(android.os.Parcel parcel) {
        super(parcel);
        this.f10063a = parcel.readString();
    }

    public java.lang.String toString() {
        return "FragmentTabHost.SavedState{" + java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)) + " curTab=" + this.f10063a + "}";
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeString(this.f10063a);
    }
}
