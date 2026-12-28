package t4;

import android.os.Parcel;
import com.google.android.gms.signin.internal.zak;

/* renamed from: t4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC2399b extends d4.b implements InterfaceC2400c {
    public AbstractBinderC2399b() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // d4.b
    protected final boolean M1(int i5, Parcel parcel, Parcel parcel2, int i6) {
        switch (i5) {
            case 3:
                d4.c.b(parcel);
                break;
            case 4:
                d4.c.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                d4.c.b(parcel);
                break;
            case 7:
                d4.c.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) d4.c.a(parcel, zak.CREATOR);
                d4.c.b(parcel);
                M(zakVar);
                break;
            case 9:
                d4.c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
