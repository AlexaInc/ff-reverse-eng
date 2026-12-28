package e;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface b extends IInterface {

    /* renamed from: e, reason: collision with root package name */
    public static final String f18380e = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    public static abstract class a extends Binder implements b {

        /* renamed from: e.b$a$a, reason: collision with other inner class name */
        private static class C0200a implements b {

            /* renamed from: g, reason: collision with root package name */
            private IBinder f18381g;

            C0200a(IBinder iBinder) {
                this.f18381g = iBinder;
            }

            @Override // e.b
            public boolean Y(InterfaceC1460a interfaceC1460a, Uri uri, Bundle bundle, List list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f18380e);
                    obtain.writeStrongInterface(interfaceC1460a);
                    C0201b.d(obtain, uri, 0);
                    C0201b.d(obtain, bundle, 0);
                    C0201b.c(obtain, list, 0);
                    this.f18381g.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // e.b
            public boolean Z0(InterfaceC1460a interfaceC1460a) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f18380e);
                    obtain.writeStrongInterface(interfaceC1460a);
                    this.f18381g.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f18381g;
            }

            @Override // e.b
            public boolean g1(InterfaceC1460a interfaceC1460a, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f18380e);
                    obtain.writeStrongInterface(interfaceC1460a);
                    C0201b.d(obtain, bundle, 0);
                    this.f18381g.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // e.b
            public boolean l0(long j5) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f18380e);
                    obtain.writeLong(j5);
                    this.f18381g.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static b f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(b.f18380e);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new C0200a(iBinder) : (b) queryLocalInterface;
        }
    }

    /* renamed from: e.b$b, reason: collision with other inner class name */
    public static class C0201b {
        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Parcel parcel, List list, int i5) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i6 = 0; i6 < size; i6++) {
                d(parcel, (Parcelable) list.get(i6), i5);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void d(Parcel parcel, Parcelable parcelable, int i5) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i5);
            }
        }
    }

    boolean Y(InterfaceC1460a interfaceC1460a, Uri uri, Bundle bundle, List list);

    boolean Z0(InterfaceC1460a interfaceC1460a);

    boolean g1(InterfaceC1460a interfaceC1460a, Bundle bundle);

    boolean l0(long j5);
}
