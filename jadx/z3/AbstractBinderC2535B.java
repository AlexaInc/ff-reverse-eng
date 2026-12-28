package z3;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: z3.B, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC2535B extends f4.n implements C {
    public static C g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return queryLocalInterface instanceof C ? (C) queryLocalInterface : new C2534A(iBinder);
    }
}
