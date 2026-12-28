package z3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.zzj;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class M extends f4.n implements InterfaceC2541f {
    public M() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // f4.n
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) f4.o.b(parcel, Bundle.CREATOR);
            f4.o.e(parcel);
            y0(readInt, readStrongBinder, bundle);
        } else if (i5 == 2) {
            int readInt2 = parcel.readInt();
            Bundle bundle2 = (Bundle) f4.o.b(parcel, Bundle.CREATOR);
            f4.o.e(parcel);
            W(readInt2, bundle2);
        } else {
            if (i5 != 3) {
                return false;
            }
            int readInt3 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) f4.o.b(parcel, zzj.CREATOR);
            f4.o.e(parcel);
            G0(readInt3, readStrongBinder2, zzjVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
