package p4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e extends i4.d implements p4.f {
    public static p4.f f(android.os.IBinder iBinder) {
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return queryLocalInterface instanceof p4.f ? (p4.f) queryLocalInterface : new p4.d(iBinder);
    }
}
