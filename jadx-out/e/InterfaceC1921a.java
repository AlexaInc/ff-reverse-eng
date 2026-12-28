package e;

/* renamed from: e.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public interface InterfaceC1921a extends android.os.IInterface {

    /* renamed from: d, reason: collision with root package name */
    public static final java.lang.String f23424d = "android$support$customtabs$ICustomTabsCallback".replace('$', io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);

    /* renamed from: e.a$b */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static java.lang.Object c(android.os.Parcel parcel, android.os.Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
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

    void D(int i9, int i10, int i11, int i12, int i13, android.os.Bundle bundle);

    void E0(int i9, int i10, android.os.Bundle bundle);

    void M0(java.lang.String str, android.os.Bundle bundle);

    void Q0(android.os.Bundle bundle);

    void T0(int i9, android.os.Bundle bundle);

    android.os.Bundle X(java.lang.String str, android.os.Bundle bundle);

    void m1(java.lang.String str, android.os.Bundle bundle);

    void n0(android.os.Bundle bundle);

    void t0(android.os.Bundle bundle);

    void t1(android.os.Bundle bundle);

    void x1(int i9, android.net.Uri uri, boolean z9, android.os.Bundle bundle);

    /* renamed from: e.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0295a extends android.os.Binder implements e.InterfaceC1921a {
        public AbstractBinderC0295a() {
            attachInterface(this, e.InterfaceC1921a.f23424d);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
            java.lang.String str = e.InterfaceC1921a.f23424d;
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i9) {
                case 2:
                    T0(parcel.readInt(), (android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    return true;
                case 3:
                    M0(parcel.readString(), (android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    return true;
                case 4:
                    t1((android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    m1(parcel.readString(), (android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    x1(parcel.readInt(), (android.net.Uri) e.InterfaceC1921a.b.c(parcel, android.net.Uri.CREATOR), parcel.readInt() != 0, (android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    return true;
                case 7:
                    android.os.Bundle X8 = X(parcel.readString(), (android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    parcel2.writeNoException();
                    e.InterfaceC1921a.b.d(parcel2, X8, 1);
                    return true;
                case 8:
                    E0(parcel.readInt(), parcel.readInt(), (android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    return true;
                case 9:
                    Q0((android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    return true;
                case 10:
                    D(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), (android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    return true;
                case 11:
                    n0((android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    return true;
                case 12:
                    t0((android.os.Bundle) e.InterfaceC1921a.b.c(parcel, android.os.Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i9, parcel, parcel2, i10);
            }
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }
    }
}
