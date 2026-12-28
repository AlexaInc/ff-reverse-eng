package m;

/* renamed from: m.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public interface InterfaceC2926a extends android.os.IInterface {

    /* renamed from: m.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0350a extends android.os.Binder implements m.InterfaceC2926a {

        /* renamed from: m.a$a$a, reason: collision with other inner class name */
        private static class C0351a implements m.InterfaceC2926a {

            /* renamed from: g, reason: collision with root package name */
            private android.os.IBinder f28754g;

            C0351a(android.os.IBinder iBinder) {
                this.f28754g = iBinder;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.f28754g;
            }

            @Override // m.InterfaceC2926a
            public boolean d0() {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                android.os.Parcel obtain2 = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.ads.identifier.provider.IAdvertisingIdService");
                    this.f28754g.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // m.InterfaceC2926a
            public java.lang.String getId() {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                android.os.Parcel obtain2 = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.ads.identifier.provider.IAdvertisingIdService");
                    this.f28754g.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static m.InterfaceC2926a f(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.ads.identifier.provider.IAdvertisingIdService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof m.InterfaceC2926a)) ? new m.InterfaceC2926a.AbstractBinderC0350a.C0351a(iBinder) : (m.InterfaceC2926a) queryLocalInterface;
        }
    }

    boolean d0();

    java.lang.String getId();
}
