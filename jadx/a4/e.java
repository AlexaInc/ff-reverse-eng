package a4;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e extends AbstractBinderC0439b implements f {
    public static f f(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return queryLocalInterface instanceof f ? (f) queryLocalInterface : new d(iBinder);
    }
}
