package p4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h extends i4.d implements p4.i {
    public static p4.i f(android.os.IBinder iBinder) {
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        return queryLocalInterface instanceof p4.i ? (p4.i) queryLocalInterface : new p4.g(iBinder);
    }
}
