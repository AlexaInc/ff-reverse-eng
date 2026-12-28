package k4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyu;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Y9 extends AbstractC1689a implements IInterface {
    Y9(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final List M1(P3.a aVar, zzyu zzyuVar) {
        Parcel f5 = f();
        N.b(f5, aVar);
        N.a(f5, zzyuVar);
        Parcel g5 = g(3, f5);
        ArrayList createTypedArrayList = g5.createTypedArrayList(zzyb.CREATOR);
        g5.recycle();
        return createTypedArrayList;
    }

    public final void N1() {
        k(2, f());
    }

    public final void b() {
        k(1, f());
    }
}
