package a4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e extends a4.AbstractBinderC0754b implements a4.f {
    public static a4.f f(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return queryLocalInterface instanceof a4.f ? (a4.f) queryLocalInterface : new a4.d(iBinder);
    }
}
