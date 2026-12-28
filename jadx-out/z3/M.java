package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class M extends f4.n implements z3.InterfaceC3514f {
    public M() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // f4.n
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 == 1) {
            int readInt = parcel.readInt();
            android.os.IBinder readStrongBinder = parcel.readStrongBinder();
            android.os.Bundle bundle = (android.os.Bundle) f4.o.b(parcel, android.os.Bundle.CREATOR);
            f4.o.e(parcel);
            y0(readInt, readStrongBinder, bundle);
        } else if (i9 == 2) {
            int readInt2 = parcel.readInt();
            android.os.Bundle bundle2 = (android.os.Bundle) f4.o.b(parcel, android.os.Bundle.CREATOR);
            f4.o.e(parcel);
            W(readInt2, bundle2);
        } else {
            if (i9 != 3) {
                return false;
            }
            int readInt3 = parcel.readInt();
            android.os.IBinder readStrongBinder2 = parcel.readStrongBinder();
            com.google.android.gms.common.internal.zzj zzjVar = (com.google.android.gms.common.internal.zzj) f4.o.b(parcel, com.google.android.gms.common.internal.zzj.CREATOR);
            f4.o.e(parcel);
            G0(readInt3, readStrongBinder2, zzjVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
