package r4;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.measurement.internal.zzpe;

/* renamed from: r4.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2335j extends com.google.android.gms.internal.measurement.O implements InterfaceC2337l {
    C2335j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // r4.InterfaceC2337l
    public final void q0(zzpe zzpeVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzpeVar);
        M1(2, f5);
    }
}
