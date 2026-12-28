package k4;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: k4.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC1810l extends AbstractBinderC1886s implements InterfaceC1821m {
    public static InterfaceC1821m f(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
        return queryLocalInterface instanceof InterfaceC1821m ? (InterfaceC1821m) queryLocalInterface : new C1799k(iBinder);
    }
}
