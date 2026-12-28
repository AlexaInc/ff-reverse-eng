package androidx.room;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface b extends android.os.IInterface {

    /* renamed from: b, reason: collision with root package name */
    public static final java.lang.String f11179b = "androidx$room$IMultiInstanceInvalidationCallback".replace('$', io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);

    public static abstract class a extends android.os.Binder implements androidx.room.b {

        /* renamed from: androidx.room.b$a$a, reason: collision with other inner class name */
        private static class C0186a implements androidx.room.b {

            /* renamed from: g, reason: collision with root package name */
            private android.os.IBinder f11180g;

            C0186a(android.os.IBinder iBinder) {
                this.f11180g = iBinder;
            }

            @Override // androidx.room.b
            public void G(java.lang.String[] strArr) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(androidx.room.b.f11179b);
                    obtain.writeStringArray(strArr);
                    this.f11180g.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.f11180g;
            }
        }

        public a() {
            attachInterface(this, androidx.room.b.f11179b);
        }

        public static androidx.room.b f(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface(androidx.room.b.f11179b);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof androidx.room.b)) ? new androidx.room.b.a.C0186a(iBinder) : (androidx.room.b) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
            java.lang.String str = androidx.room.b.f11179b;
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i9 != 1) {
                return super.onTransact(i9, parcel, parcel2, i10);
            }
            G(parcel.createStringArray());
            return true;
        }
    }

    void G(java.lang.String[] strArr);
}
