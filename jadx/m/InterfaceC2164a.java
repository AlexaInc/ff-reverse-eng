package m;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: m.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC2164a extends IInterface {

    /* renamed from: m.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0232a extends Binder implements InterfaceC2164a {

        /* renamed from: m.a$a$a, reason: collision with other inner class name */
        private static class C0233a implements InterfaceC2164a {

            /* renamed from: g, reason: collision with root package name */
            private IBinder f21836g;

            C0233a(IBinder iBinder) {
                this.f21836g = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f21836g;
            }

            @Override // m.InterfaceC2164a
            public boolean d0() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.ads.identifier.provider.IAdvertisingIdService");
                    this.f21836g.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // m.InterfaceC2164a
            public String getId() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.ads.identifier.provider.IAdvertisingIdService");
                    this.f21836g.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static InterfaceC2164a f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.ads.identifier.provider.IAdvertisingIdService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC2164a)) ? new C0233a(iBinder) : (InterfaceC2164a) queryLocalInterface;
        }
    }

    boolean d0();

    String getId();
}
