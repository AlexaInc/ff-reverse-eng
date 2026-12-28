package r4;

import android.os.Parcel;
import com.google.android.gms.measurement.internal.zzpe;

/* renamed from: r4.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC2336k extends com.google.android.gms.internal.measurement.P implements InterfaceC2337l {
    public AbstractBinderC2336k() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 != 2) {
            return false;
        }
        zzpe zzpeVar = (zzpe) com.google.android.gms.internal.measurement.Q.a(parcel, zzpe.CREATOR);
        com.google.android.gms.internal.measurement.Q.c(parcel);
        q0(zzpeVar);
        return true;
    }
}
