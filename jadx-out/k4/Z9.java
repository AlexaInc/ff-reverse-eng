package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Z9 extends k4.AbstractC2389a implements k4.ba {
    Z9(android.os.IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // k4.ba
    public final k4.Y9 c1(P3.a aVar, com.google.android.gms.internal.mlkit_vision_barcode.zzyd zzydVar) {
        k4.Y9 y9;
        android.os.Parcel f9 = f();
        k4.N.b(f9, aVar);
        k4.N.a(f9, zzydVar);
        android.os.Parcel g9 = g(1, f9);
        android.os.IBinder readStrongBinder = g9.readStrongBinder();
        if (readStrongBinder == null) {
            y9 = null;
        } else {
            android.os.IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            y9 = queryLocalInterface instanceof k4.Y9 ? (k4.Y9) queryLocalInterface : new k4.Y9(readStrongBinder);
        }
        g9.recycle();
        return y9;
    }
}
