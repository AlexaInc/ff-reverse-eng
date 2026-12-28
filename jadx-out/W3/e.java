package W3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        android.net.Uri uri = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                str = A3.a.q(parcel, D9);
            } else if (w9 != 2) {
                A3.a.L(parcel, D9);
            } else {
                uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.internal.player.StockProfileImageEntity(str, uri);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.internal.player.StockProfileImageEntity[i9];
    }
}
