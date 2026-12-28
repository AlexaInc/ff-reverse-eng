package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ParcelableSparseBooleanArray extends android.util.SparseBooleanArray implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.internal.ParcelableSparseBooleanArray> CREATOR = new com.google.android.material.internal.ParcelableSparseBooleanArray.a();

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.internal.ParcelableSparseBooleanArray createFromParcel(android.os.Parcel parcel) {
            int readInt = parcel.readInt();
            com.google.android.material.internal.ParcelableSparseBooleanArray parcelableSparseBooleanArray = new com.google.android.material.internal.ParcelableSparseBooleanArray(readInt);
            int[] iArr = new int[readInt];
            boolean[] zArr = new boolean[readInt];
            parcel.readIntArray(iArr);
            parcel.readBooleanArray(zArr);
            for (int i9 = 0; i9 < readInt; i9++) {
                parcelableSparseBooleanArray.put(iArr[i9], zArr[i9]);
            }
            return parcelableSparseBooleanArray;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.internal.ParcelableSparseBooleanArray[] newArray(int i9) {
            return new com.google.android.material.internal.ParcelableSparseBooleanArray[i9];
        }
    }

    public ParcelableSparseBooleanArray(int i9) {
        super(i9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int[] iArr = new int[size()];
        boolean[] zArr = new boolean[size()];
        for (int i10 = 0; i10 < size(); i10++) {
            iArr[i10] = keyAt(i10);
            zArr[i10] = valueAt(i10);
        }
        parcel.writeInt(size());
        parcel.writeIntArray(iArr);
        parcel.writeBooleanArray(zArr);
    }
}
