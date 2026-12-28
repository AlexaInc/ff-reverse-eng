package k4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.mlkit_vision_barcode.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;

/* renamed from: k4.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1788j extends AbstractC1689a implements IInterface {
    C1788j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void M1() {
        k(3, f());
    }

    public final zzu[] N1(P3.a aVar, zzan zzanVar) {
        Parcel f5 = f();
        N.b(f5, aVar);
        N.a(f5, zzanVar);
        Parcel g5 = g(1, f5);
        zzu[] zzuVarArr = (zzu[]) g5.createTypedArray(zzu.CREATOR);
        g5.recycle();
        return zzuVarArr;
    }

    public final zzu[] O1(P3.a aVar, zzan zzanVar) {
        Parcel f5 = f();
        N.b(f5, aVar);
        N.a(f5, zzanVar);
        Parcel g5 = g(2, f5);
        zzu[] zzuVarArr = (zzu[]) g5.createTypedArray(zzu.CREATOR);
        g5.recycle();
        return zzuVarArr;
    }
}
