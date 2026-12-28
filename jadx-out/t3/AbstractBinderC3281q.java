package t3;

/* renamed from: t3.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC3281q extends c4.c implements t3.InterfaceC3282r {
    public AbstractBinderC3281q() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // c4.c
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        switch (i9) {
            case 101:
                com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) c4.d.a(parcel, com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR);
                com.google.android.gms.common.api.Status status = (com.google.android.gms.common.api.Status) c4.d.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
                c4.d.b(parcel);
                u0(googleSignInAccount, status);
                break;
            case 102:
                com.google.android.gms.common.api.Status status2 = (com.google.android.gms.common.api.Status) c4.d.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
                c4.d.b(parcel);
                H0(status2);
                break;
            case 103:
                com.google.android.gms.common.api.Status status3 = (com.google.android.gms.common.api.Status) c4.d.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
                c4.d.b(parcel);
                s0(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
