package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class J extends f4.AbstractC1954a implements z3.L {
    J(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // z3.L
    public final int b() {
        android.os.Parcel f9 = f(2, g());
        int readInt = f9.readInt();
        f9.recycle();
        return readInt;
    }

    @Override // z3.L
    public final P3.a c() {
        android.os.Parcel f9 = f(1, g());
        P3.a g9 = P3.a.AbstractBinderC0061a.g(f9.readStrongBinder());
        f9.recycle();
        return g9;
    }
}
