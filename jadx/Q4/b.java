package Q4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import m4.AbstractBinderC2173b;
import m4.AbstractC2172a;
import m4.AbstractC2174c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface b extends IInterface {

    public static abstract class a extends AbstractBinderC2173b implements b {

        /* renamed from: Q4.b$a$a, reason: collision with other inner class name */
        public static class C0041a extends AbstractC2172a implements b {
            C0041a(IBinder iBinder) {
                super(iBinder, "com.google.android.play.agesignals.protocol.IAgeSignalsService");
            }

            @Override // Q4.b
            public void T(String str, Bundle bundle, c cVar) {
                Parcel f5 = f();
                f5.writeString(str);
                AbstractC2174c.c(f5, bundle);
                AbstractC2174c.d(f5, cVar);
                g(1, f5);
            }

            @Override // Q4.b
            public void r1(String str, Bundle bundle, Q4.a aVar) {
                Parcel f5 = f();
                f5.writeString(str);
                AbstractC2174c.c(f5, bundle);
                AbstractC2174c.d(f5, aVar);
                g(2, f5);
            }
        }

        public static b g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            return queryLocalInterface instanceof b ? (b) queryLocalInterface : new C0041a(iBinder);
        }
    }

    void T(String str, Bundle bundle, c cVar);

    void r1(String str, Bundle bundle, Q4.a aVar);
}
