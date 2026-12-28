package f;

/* renamed from: f.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public interface InterfaceC1941a extends android.os.IInterface {

    /* renamed from: f, reason: collision with root package name */
    public static final java.lang.String f23651f = "android$support$v4$app$INotificationSideChannel".replace('$', io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);

    /* renamed from: f.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0301a extends android.os.Binder implements f.InterfaceC1941a {

        /* renamed from: f.a$a$a, reason: collision with other inner class name */
        private static class C0302a implements f.InterfaceC1941a {

            /* renamed from: g, reason: collision with root package name */
            private android.os.IBinder f23652g;

            C0302a(android.os.IBinder iBinder) {
                this.f23652g = iBinder;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.f23652g;
            }

            @Override // f.InterfaceC1941a
            public void u1(java.lang.String str, int i9, java.lang.String str2, android.app.Notification notification) {
                android.os.Parcel obtain = android.os.Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(f.InterfaceC1941a.f23651f);
                    obtain.writeString(str);
                    obtain.writeInt(i9);
                    obtain.writeString(str2);
                    f.InterfaceC1941a.b.b(obtain, notification, 0);
                    this.f23652g.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static f.InterfaceC1941a f(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface(f.InterfaceC1941a.f23651f);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof f.InterfaceC1941a)) ? new f.InterfaceC1941a.AbstractBinderC0301a.C0302a(iBinder) : (f.InterfaceC1941a) queryLocalInterface;
        }
    }

    /* renamed from: f.a$b */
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

    void u1(java.lang.String str, int i9, java.lang.String str2, android.app.Notification notification);
}
