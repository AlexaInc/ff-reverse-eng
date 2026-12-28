package t4;

/* renamed from: t4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC3288b extends d4.b implements t4.InterfaceC3289c {
    public AbstractBinderC3288b() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // d4.b
    protected final boolean M1(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        switch (i9) {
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
                com.google.android.gms.signin.internal.zak zakVar = (com.google.android.gms.signin.internal.zak) d4.c.a(parcel, com.google.android.gms.signin.internal.zak.CREATOR);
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
