package p4;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h extends i4.d implements i {
    public static i f(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        return queryLocalInterface instanceof i ? (i) queryLocalInterface : new g(iBinder);
    }
}
