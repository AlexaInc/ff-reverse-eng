package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ParcelableSparseIntArray extends android.util.SparseIntArray implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.internal.ParcelableSparseIntArray> CREATOR = new com.google.android.material.internal.ParcelableSparseIntArray.a();

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.internal.ParcelableSparseIntArray createFromParcel(android.os.Parcel parcel) {
            int readInt = parcel.readInt();
            com.google.android.material.internal.ParcelableSparseIntArray parcelableSparseIntArray = new com.google.android.material.internal.ParcelableSparseIntArray(readInt);
            int[] iArr = new int[readInt];
            int[] iArr2 = new int[readInt];
            parcel.readIntArray(iArr);
            parcel.readIntArray(iArr2);
            for (int i9 = 0; i9 < readInt; i9++) {
                parcelableSparseIntArray.put(iArr[i9], iArr2[i9]);
            }
            return parcelableSparseIntArray;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.internal.ParcelableSparseIntArray[] newArray(int i9) {
            return new com.google.android.material.internal.ParcelableSparseIntArray[i9];
        }
    }

    public ParcelableSparseIntArray(int i9) {
        super(i9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int[] iArr = new int[size()];
        int[] iArr2 = new int[size()];
        for (int i10 = 0; i10 < size(); i10++) {
            iArr[i10] = keyAt(i10);
            iArr2[i10] = valueAt(i10);
        }
        parcel.writeInt(size());
        parcel.writeIntArray(iArr);
        parcel.writeIntArray(iArr2);
    }
}
