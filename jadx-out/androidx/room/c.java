package androidx.room;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface c extends android.os.IInterface {

    /* renamed from: c, reason: collision with root package name */
    public static final java.lang.String f11181c = "androidx$room$IMultiInstanceInvalidationService".replace('$', io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);

    public static abstract class a extends android.os.Binder implements androidx.room.c {

        /* renamed from: androidx.room.c$a$a, reason: collision with other inner class name */
        private static class C0187a implements androidx.room.c {

            /* renamed from: g, reason: collision with root package name */
            private android.os.IBinder f11182g;

            C0187a(android.os.IBinder iBinder) {
                this.f11182g = iBinder;
            }

            @Override // androidx.room.c
            public int U(androidx.room.b bVar, java.lang.String str) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                android.os.Parcel obtain2 = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(androidx.room.c.f11181c);
                    obtain.writeStrongInterface(bVar);
                    obtain.writeString(str);
                    this.f11182g.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.f11182g;
            }

            @Override // androidx.room.c
            public void q1(int i9, java.lang.String[] strArr) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(androidx.room.c.f11181c);
                    obtain.writeInt(i9);
                    obtain.writeStringArray(strArr);
                    this.f11182g.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, androidx.room.c.f11181c);
        }

        public static androidx.room.c f(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface(androidx.room.c.f11181c);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof androidx.room.c)) ? new androidx.room.c.a.C0187a(iBinder) : (androidx.room.c) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
            java.lang.String str = androidx.room.c.f11181c;
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i9 == 1) {
                int U8 = U(androidx.room.b.a.f(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(U8);
            } else if (i9 == 2) {
                D1(androidx.room.b.a.f(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i9 != 3) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                q1(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }
    }

    void D1(androidx.room.b bVar, int i9);

    int U(androidx.room.b bVar, java.lang.String str);

    void q1(int i9, java.lang.String[] strArr);
}
