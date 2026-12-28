package x2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: x2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC2453a extends IInterface {

    /* renamed from: x2.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0261a extends Binder implements InterfaceC2453a {

        /* renamed from: x2.a$a$a, reason: collision with other inner class name */
        private static class C0262a implements InterfaceC2453a {

            /* renamed from: g, reason: collision with root package name */
            private IBinder f23870g;

            C0262a(IBinder iBinder) {
                this.f23870g = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23870g;
            }

            @Override // x2.InterfaceC2453a
            public int z(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.facebook.ppml.receiver.IReceiverService");
                    b.b(obtain, bundle, 0);
                    this.f23870g.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static InterfaceC2453a f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.facebook.ppml.receiver.IReceiverService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC2453a)) ? new C0262a(iBinder) : (InterfaceC2453a) queryLocalInterface;
        }
    }

    /* renamed from: x2.a$b */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Parcel parcel, Parcelable parcelable, int i5) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i5);
            }
        }
    }

    int z(Bundle bundle);
}
