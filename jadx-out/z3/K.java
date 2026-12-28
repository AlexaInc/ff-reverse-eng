package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class K extends f4.n implements z3.L {
    public K() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static z3.L g(android.os.IBinder iBinder) {
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return queryLocalInterface instanceof z3.L ? (z3.L) queryLocalInterface : new z3.J(iBinder);
    }

    @Override // f4.n
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 == 1) {
            P3.a c9 = c();
            parcel2.writeNoException();
            f4.o.d(parcel2, c9);
        } else {
            if (i9 != 2) {
                return false;
            }
            int b9 = b();
            parcel2.writeNoException();
            parcel2.writeInt(b9);
        }
        return true;
    }
}
