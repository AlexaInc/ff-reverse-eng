package m4;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: m4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC2173b extends Binder implements IInterface {
    protected AbstractBinderC2173b(String str) {
        attachInterface(this, str);
    }

    protected abstract boolean f(int i5, Parcel parcel, Parcel parcel2, int i6);

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i5, parcel, parcel2, i6)) {
            return true;
        }
        return f(i5, parcel, parcel2, i6);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
