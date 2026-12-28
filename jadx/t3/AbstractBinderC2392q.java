package t3;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* renamed from: t3.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC2392q extends c4.c implements InterfaceC2393r {
    public AbstractBinderC2392q() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // c4.c
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        switch (i5) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) c4.d.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) c4.d.a(parcel, Status.CREATOR);
                c4.d.b(parcel);
                u0(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) c4.d.a(parcel, Status.CREATOR);
                c4.d.b(parcel);
                H0(status2);
                break;
            case 103:
                Status status3 = (Status) c4.d.a(parcel, Status.CREATOR);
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
