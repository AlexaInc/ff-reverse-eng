package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class v extends V4.p implements V4.w {
    public static V4.w g(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
        return queryLocalInterface instanceof V4.w ? (V4.w) queryLocalInterface : new V4.u(iBinder);
    }
}
