package z3;

import P3.a;
import android.os.IBinder;
import android.os.Parcel;
import f4.AbstractC1484a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J extends AbstractC1484a implements L {
    J(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // z3.L
    public final int b() {
        Parcel f5 = f(2, g());
        int readInt = f5.readInt();
        f5.recycle();
        return readInt;
    }

    @Override // z3.L
    public final P3.a c() {
        Parcel f5 = f(1, g());
        P3.a g5 = a.AbstractBinderC0038a.g(f5.readStrongBinder());
        f5.recycle();
        return g5;
    }
}
