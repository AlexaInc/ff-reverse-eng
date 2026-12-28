package k4;

/* renamed from: k4.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC2510l extends k4.AbstractBinderC2586s implements k4.InterfaceC2521m {
    public static k4.InterfaceC2521m f(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
        return queryLocalInterface instanceof k4.InterfaceC2521m ? (k4.InterfaceC2521m) queryLocalInterface : new k4.C2499k(iBinder);
    }
}
