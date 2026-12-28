package h4;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: h4.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC1557k extends AbstractBinderC1569q implements InterfaceC1559l {
    public static InterfaceC1559l g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.recall.IRecallService");
        return queryLocalInterface instanceof InterfaceC1559l ? (InterfaceC1559l) queryLocalInterface : new C1555j(iBinder);
    }
}
