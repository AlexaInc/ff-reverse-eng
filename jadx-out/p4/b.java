package p4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b extends i4.d implements p4.c {
    public static p4.c f(android.os.IBinder iBinder) {
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
        return queryLocalInterface instanceof p4.c ? (p4.c) queryLocalInterface : new p4.C3117a(iBinder);
    }
}
