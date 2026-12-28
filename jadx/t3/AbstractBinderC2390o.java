package t3;

import android.os.Parcel;

/* renamed from: t3.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC2390o extends c4.c implements InterfaceC2391p {
    public AbstractBinderC2390o() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // c4.c
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 1) {
            L();
        } else {
            if (i5 != 2) {
                return false;
            }
            s();
        }
        return true;
    }
}
