package P3;

import android.os.IBinder;
import android.os.IInterface;
import f4.n;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface a extends IInterface {

    /* renamed from: P3.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0038a extends n implements a {
        public AbstractBinderC0038a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static a g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return queryLocalInterface instanceof a ? (a) queryLocalInterface : new c(iBinder);
        }
    }
}
