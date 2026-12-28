package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class aa extends k4.AbstractBinderC2586s implements k4.ba {
    public static k4.ba f(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        return queryLocalInterface instanceof k4.ba ? (k4.ba) queryLocalInterface : new k4.Z9(iBinder);
    }
}
