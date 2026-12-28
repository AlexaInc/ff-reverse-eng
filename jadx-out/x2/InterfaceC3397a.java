package x2;

/* renamed from: x2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public interface InterfaceC3397a extends android.os.IInterface {

    /* renamed from: x2.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0403a extends android.os.Binder implements x2.InterfaceC3397a {

        /* renamed from: x2.a$a$a, reason: collision with other inner class name */
        private static class C0404a implements x2.InterfaceC3397a {

            /* renamed from: g, reason: collision with root package name */
            private android.os.IBinder f32135g;

            C0404a(android.os.IBinder iBinder) {
                this.f32135g = iBinder;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.f32135g;
            }

            @Override // x2.InterfaceC3397a
            public int z(android.os.Bundle bundle) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                android.os.Parcel obtain2 = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.facebook.ppml.receiver.IReceiverService");
                    x2.InterfaceC3397a.b.b(obtain, bundle, 0);
                    this.f32135g.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static x2.InterfaceC3397a f(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.facebook.ppml.receiver.IReceiverService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof x2.InterfaceC3397a)) ? new x2.InterfaceC3397a.AbstractBinderC0403a.C0404a(iBinder) : (x2.InterfaceC3397a) queryLocalInterface;
        }
    }

    /* renamed from: x2.a$b */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static void b(android.os.Parcel parcel, android.os.Parcelable parcelable, int i9) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i9);
            }
        }
    }

    int z(android.os.Bundle bundle);
}
