package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.room.b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface c extends IInterface {

    /* renamed from: c, reason: collision with root package name */
    public static final String f8215c = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    public static abstract class a extends Binder implements c {

        /* renamed from: androidx.room.c$a$a, reason: collision with other inner class name */
        private static class C0123a implements c {

            /* renamed from: g, reason: collision with root package name */
            private IBinder f8216g;

            C0123a(IBinder iBinder) {
                this.f8216g = iBinder;
            }

            @Override // androidx.room.c
            public int U(b bVar, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(c.f8215c);
                    obtain.writeStrongInterface(bVar);
                    obtain.writeString(str);
                    this.f8216g.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8216g;
            }

            @Override // androidx.room.c
            public void q1(int i5, String[] strArr) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(c.f8215c);
                    obtain.writeInt(i5);
                    obtain.writeStringArray(strArr);
                    this.f8216g.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, c.f8215c);
        }

        public static c f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(c.f8215c);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof c)) ? new C0123a(iBinder) : (c) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
            String str = c.f8215c;
            if (i5 >= 1 && i5 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i5 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i5 == 1) {
                int U5 = U(b.a.f(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(U5);
            } else if (i5 == 2) {
                D1(b.a.f(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i5 != 3) {
                    return super.onTransact(i5, parcel, parcel2, i6);
                }
                q1(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }
    }

    void D1(b bVar, int i5);

    int U(b bVar, String str);

    void q1(int i5, String[] strArr);
}
