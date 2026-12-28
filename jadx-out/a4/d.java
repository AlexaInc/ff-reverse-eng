package a4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d extends a4.AbstractC0753a implements a4.f {
    d(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // a4.f
    public final boolean I(boolean z9) {
        android.os.Parcel f9 = f();
        a4.c.a(f9, true);
        android.os.Parcel g9 = g(2, f9);
        boolean b9 = a4.c.b(g9);
        g9.recycle();
        return b9;
    }

    @Override // a4.f
    public final java.lang.String a() {
        android.os.Parcel g9 = g(1, f());
        java.lang.String readString = g9.readString();
        g9.recycle();
        return readString;
    }
}
