package p4;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e extends i4.d implements f {
    public static f f(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return queryLocalInterface instanceof f ? (f) queryLocalInterface : new d(iBinder);
    }
}
