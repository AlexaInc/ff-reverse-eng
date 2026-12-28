package n3;

import Y2.b;
import Y2.c;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: n3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC2239a extends IInterface {

    /* renamed from: n3.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0239a extends b implements InterfaceC2239a {

        /* renamed from: n3.a$a$a, reason: collision with other inner class name */
        public static class C0240a extends Y2.a implements InterfaceC2239a {
            C0240a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // n3.InterfaceC2239a
            public final Bundle Z(Bundle bundle) {
                Parcel f5 = f();
                c.b(f5, bundle);
                Parcel g5 = g(f5);
                Bundle bundle2 = (Bundle) c.a(g5, Bundle.CREATOR);
                g5.recycle();
                return bundle2;
            }
        }

        public static InterfaceC2239a f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return queryLocalInterface instanceof InterfaceC2239a ? (InterfaceC2239a) queryLocalInterface : new C0240a(iBinder);
        }
    }

    Bundle Z(Bundle bundle);
}
