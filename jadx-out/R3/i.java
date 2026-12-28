package R3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        byte[] bArr = null;
        java.util.ArrayList arrayList = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                bArr = A3.a.g(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.fido.common.Transport.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor(str, bArr, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor[i9];
    }
}
