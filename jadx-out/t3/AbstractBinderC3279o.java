package t3;

/* renamed from: t3.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC3279o extends c4.c implements t3.InterfaceC3280p {
    public AbstractBinderC3279o() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // c4.c
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 == 1) {
            L();
        } else {
            if (i9 != 2) {
                return false;
            }
            s();
        }
        return true;
    }
}
