package z3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class K extends f4.n implements L {
    public K() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static L g(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return queryLocalInterface instanceof L ? (L) queryLocalInterface : new J(iBinder);
    }

    @Override // f4.n
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 1) {
            P3.a c5 = c();
            parcel2.writeNoException();
            f4.o.d(parcel2, c5);
        } else {
            if (i5 != 2) {
                return false;
            }
            int b5 = b();
            parcel2.writeNoException();
            parcel2.writeInt(b5);
        }
        return true;
    }
}
