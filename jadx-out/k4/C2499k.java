package k4;

/* renamed from: k4.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2499k extends k4.AbstractC2389a implements k4.InterfaceC2521m {
    C2499k(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // k4.InterfaceC2521m
    public final k4.C2488j L1(P3.a aVar, com.google.android.gms.internal.mlkit_vision_barcode.zzah zzahVar) {
        k4.C2488j c2488j;
        android.os.Parcel f9 = f();
        k4.N.b(f9, aVar);
        k4.N.a(f9, zzahVar);
        android.os.Parcel g9 = g(1, f9);
        android.os.IBinder readStrongBinder = g9.readStrongBinder();
        if (readStrongBinder == null) {
            c2488j = null;
        } else {
            android.os.IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            c2488j = queryLocalInterface instanceof k4.C2488j ? (k4.C2488j) queryLocalInterface : new k4.C2488j(readStrongBinder);
        }
        g9.recycle();
        return c2488j;
    }
}
