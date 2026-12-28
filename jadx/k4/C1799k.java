package k4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;

/* renamed from: k4.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1799k extends AbstractC1689a implements InterfaceC1821m {
    C1799k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // k4.InterfaceC1821m
    public final C1788j L1(P3.a aVar, zzah zzahVar) {
        C1788j c1788j;
        Parcel f5 = f();
        N.b(f5, aVar);
        N.a(f5, zzahVar);
        Parcel g5 = g(1, f5);
        IBinder readStrongBinder = g5.readStrongBinder();
        if (readStrongBinder == null) {
            c1788j = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            c1788j = queryLocalInterface instanceof C1788j ? (C1788j) queryLocalInterface : new C1788j(readStrongBinder);
        }
        g5.recycle();
        return c1788j;
    }
}
