package q3;

/* renamed from: q3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3140a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.util.ArrayList arrayList = null;
        com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount = null;
        android.app.PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    arrayList = A3.a.s(parcel, D9);
                    break;
                case 5:
                    googleSignInAccount = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) A3.a.p(parcel, D9, com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR);
                    break;
                case 6:
                    pendingIntent = (android.app.PendingIntent) A3.a.p(parcel, D9, android.app.PendingIntent.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.identity.AuthorizationResult(str, str2, str3, arrayList, googleSignInAccount, pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.identity.AuthorizationResult[i9];
    }
}
