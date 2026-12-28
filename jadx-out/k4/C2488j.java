package k4;

/* renamed from: k4.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2488j extends k4.AbstractC2389a implements android.os.IInterface {
    C2488j(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void M1() {
        k(3, f());
    }

    public final com.google.android.gms.internal.mlkit_vision_barcode.zzu[] N1(P3.a aVar, com.google.android.gms.internal.mlkit_vision_barcode.zzan zzanVar) {
        android.os.Parcel f9 = f();
        k4.N.b(f9, aVar);
        k4.N.a(f9, zzanVar);
        android.os.Parcel g9 = g(1, f9);
        com.google.android.gms.internal.mlkit_vision_barcode.zzu[] zzuVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzu[]) g9.createTypedArray(com.google.android.gms.internal.mlkit_vision_barcode.zzu.CREATOR);
        g9.recycle();
        return zzuVarArr;
    }

    public final com.google.android.gms.internal.mlkit_vision_barcode.zzu[] O1(P3.a aVar, com.google.android.gms.internal.mlkit_vision_barcode.zzan zzanVar) {
        android.os.Parcel f9 = f();
        k4.N.b(f9, aVar);
        k4.N.a(f9, zzanVar);
        android.os.Parcel g9 = g(2, f9);
        com.google.android.gms.internal.mlkit_vision_barcode.zzu[] zzuVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzu[]) g9.createTypedArray(com.google.android.gms.internal.mlkit_vision_barcode.zzu.CREATOR);
        g9.recycle();
        return zzuVarArr;
    }
}
