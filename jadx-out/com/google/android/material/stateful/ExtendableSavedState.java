package com.google.android.material.stateful;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ExtendableSavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator<com.google.android.material.stateful.ExtendableSavedState> CREATOR = new com.google.android.material.stateful.ExtendableSavedState.a();

    /* renamed from: c, reason: collision with root package name */
    public final y.i f20846c;

    class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.stateful.ExtendableSavedState createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.stateful.ExtendableSavedState(parcel, null, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.stateful.ExtendableSavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            return new com.google.android.material.stateful.ExtendableSavedState(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.stateful.ExtendableSavedState[] newArray(int i9) {
            return new com.google.android.material.stateful.ExtendableSavedState[i9];
        }
    }

    /* synthetic */ ExtendableSavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader, com.google.android.material.stateful.ExtendableSavedState.a aVar) {
        this(parcel, classLoader);
    }

    public java.lang.String toString() {
        return "ExtendableSavedState{" + java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)) + " states=" + this.f20846c + "}";
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        int size = this.f20846c.size();
        parcel.writeInt(size);
        java.lang.String[] strArr = new java.lang.String[size];
        android.os.Bundle[] bundleArr = new android.os.Bundle[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = (java.lang.String) this.f20846c.h(i10);
            bundleArr[i10] = (android.os.Bundle) this.f20846c.l(i10);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    private ExtendableSavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        java.lang.String[] strArr = new java.lang.String[readInt];
        parcel.readStringArray(strArr);
        android.os.Bundle[] bundleArr = new android.os.Bundle[readInt];
        parcel.readTypedArray(bundleArr, android.os.Bundle.CREATOR);
        this.f20846c = new y.i(readInt);
        for (int i9 = 0; i9 < readInt; i9++) {
            this.f20846c.put(strArr[i9], bundleArr[i9]);
        }
    }
}
