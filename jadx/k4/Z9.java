package k4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyd;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Z9 extends AbstractC1689a implements ba {
    Z9(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // k4.ba
    public final Y9 c1(P3.a aVar, zzyd zzydVar) {
        Y9 y9;
        Parcel f5 = f();
        N.b(f5, aVar);
        N.a(f5, zzydVar);
        Parcel g5 = g(1, f5);
        IBinder readStrongBinder = g5.readStrongBinder();
        if (readStrongBinder == null) {
            y9 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            y9 = queryLocalInterface instanceof Y9 ? (Y9) queryLocalInterface : new Y9(readStrongBinder);
        }
        g5.recycle();
        return y9;
    }
}
