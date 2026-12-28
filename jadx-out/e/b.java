package e;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface b extends android.os.IInterface {

    /* renamed from: e, reason: collision with root package name */
    public static final java.lang.String f23425e = "android$support$customtabs$ICustomTabsService".replace('$', io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);

    public static abstract class a extends android.os.Binder implements e.b {

        /* renamed from: e.b$a$a, reason: collision with other inner class name */
        private static class C0296a implements e.b {

            /* renamed from: g, reason: collision with root package name */
            private android.os.IBinder f23426g;

            C0296a(android.os.IBinder iBinder) {
                this.f23426g = iBinder;
            }

            @Override // e.b
            public boolean Y(e.InterfaceC1921a interfaceC1921a, android.net.Uri uri, android.os.Bundle bundle, java.util.List list) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                android.os.Parcel obtain2 = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(e.b.f23425e);
                    obtain.writeStrongInterface(interfaceC1921a);
                    e.b.C0297b.d(obtain, uri, 0);
                    e.b.C0297b.d(obtain, bundle, 0);
                    e.b.C0297b.c(obtain, list, 0);
                    this.f23426g.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // e.b
            public boolean Z0(e.InterfaceC1921a interfaceC1921a) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                android.os.Parcel obtain2 = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(e.b.f23425e);
                    obtain.writeStrongInterface(interfaceC1921a);
                    this.f23426g.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.f23426g;
            }

            @Override // e.b
            public boolean g1(e.InterfaceC1921a interfaceC1921a, android.os.Bundle bundle) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                android.os.Parcel obtain2 = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(e.b.f23425e);
                    obtain.writeStrongInterface(interfaceC1921a);
                    e.b.C0297b.d(obtain, bundle, 0);
                    this.f23426g.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // e.b
            public boolean l0(long j9) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                android.os.Parcel obtain2 = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(e.b.f23425e);
                    obtain.writeLong(j9);
                    this.f23426g.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static e.b f(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface(e.b.f23425e);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof e.b)) ? new e.b.a.C0296a(iBinder) : (e.b) queryLocalInterface;
        }
    }

    /* renamed from: e.b$b, reason: collision with other inner class name */
    public static class C0297b {
        /* JADX INFO: Access modifiers changed from: private */
        public static void c(android.os.Parcel parcel, java.util.List list, int i9) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i10 = 0; i10 < size; i10++) {
                d(parcel, (android.os.Parcelable) list.get(i10), i9);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void d(android.os.Parcel parcel, android.os.Parcelable parcelable, int i9) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i9);
            }
        }
    }

    boolean Y(e.InterfaceC1921a interfaceC1921a, android.net.Uri uri, android.os.Bundle bundle, java.util.List list);

    boolean Z0(e.InterfaceC1921a interfaceC1921a);

    boolean g1(e.InterfaceC1921a interfaceC1921a, android.os.Bundle bundle);

    boolean l0(long j9);
}
