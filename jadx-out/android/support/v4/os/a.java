package android.support.v4.os;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface a extends android.os.IInterface {

    /* renamed from: a, reason: collision with root package name */
    public static final java.lang.String f6989a = "android$support$v4$os$IResultReceiver".replace('$', io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);

    /* renamed from: android.support.v4.os.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0141a extends android.os.Binder implements android.support.v4.os.a {

        /* renamed from: android.support.v4.os.a$a$a, reason: collision with other inner class name */
        private static class C0142a implements android.support.v4.os.a {

            /* renamed from: g, reason: collision with root package name */
            private android.os.IBinder f6990g;

            C0142a(android.os.IBinder iBinder) {
                this.f6990g = iBinder;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.f6990g;
            }
        }

        public AbstractBinderC0141a() {
            attachInterface(this, android.support.v4.os.a.f6989a);
        }

        public static android.support.v4.os.a f(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface(android.support.v4.os.a.f6989a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof android.support.v4.os.a)) ? new android.support.v4.os.a.AbstractBinderC0141a.C0142a(iBinder) : (android.support.v4.os.a) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
            java.lang.String str = android.support.v4.os.a.f6989a;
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
            J1(parcel.readInt(), (android.os.Bundle) android.support.v4.os.a.b.b(parcel, android.os.Bundle.CREATOR));
            return true;
        }
    }

    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static java.lang.Object b(android.os.Parcel parcel, android.os.Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void J1(int i9, android.os.Bundle bundle);
}
