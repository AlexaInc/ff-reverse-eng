package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.DriveId driveId = null;
        java.lang.String str = null;
        android.os.ParcelFileDescriptor parcelFileDescriptor = null;
        android.os.ParcelFileDescriptor parcelFileDescriptor2 = null;
        com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle = null;
        java.util.ArrayList arrayList = null;
        android.os.IBinder iBinder = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    driveId = (com.google.android.gms.drive.DriveId) A3.a.p(parcel, D9, com.google.android.gms.drive.DriveId.CREATOR);
                    break;
                case 3:
                    str = A3.a.q(parcel, D9);
                    break;
                case 4:
                    parcelFileDescriptor = (android.os.ParcelFileDescriptor) A3.a.p(parcel, D9, android.os.ParcelFileDescriptor.CREATOR);
                    break;
                case 5:
                    parcelFileDescriptor2 = (android.os.ParcelFileDescriptor) A3.a.p(parcel, D9, android.os.ParcelFileDescriptor.CREATOR);
                    break;
                case 6:
                    metadataBundle = (com.google.android.gms.drive.metadata.internal.MetadataBundle) A3.a.p(parcel, D9, com.google.android.gms.drive.metadata.internal.MetadataBundle.CREATOR);
                    break;
                case 7:
                    arrayList = A3.a.s(parcel, D9);
                    break;
                case 8:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 9:
                    iBinder = A3.a.E(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.events.CompletionEvent(driveId, str, parcelFileDescriptor, parcelFileDescriptor2, metadataBundle, arrayList, i9, iBinder);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.events.CompletionEvent[i9];
    }
}
