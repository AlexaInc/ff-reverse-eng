package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Y9 extends k4.AbstractC2389a implements android.os.IInterface {
    Y9(android.os.IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final java.util.List M1(P3.a aVar, com.google.android.gms.internal.mlkit_vision_barcode.zzyu zzyuVar) {
        android.os.Parcel f9 = f();
        k4.N.b(f9, aVar);
        k4.N.a(f9, zzyuVar);
        android.os.Parcel g9 = g(3, f9);
        java.util.ArrayList createTypedArrayList = g9.createTypedArrayList(com.google.android.gms.internal.mlkit_vision_barcode.zzyb.CREATOR);
        g9.recycle();
        return createTypedArrayList;
    }

    public final void N1() {
        k(2, f());
    }

    public final void b() {
        k(1, f());
    }
}
