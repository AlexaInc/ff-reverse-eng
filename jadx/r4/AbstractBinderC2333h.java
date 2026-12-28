package r4;

import android.os.Parcel;
import com.google.android.gms.measurement.internal.zzov;
import java.util.ArrayList;

/* renamed from: r4.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC2333h extends com.google.android.gms.internal.measurement.P implements InterfaceC2334i {
    public AbstractBinderC2333h() {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 != 2) {
            return false;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(zzov.CREATOR);
        com.google.android.gms.internal.measurement.Q.c(parcel);
        h1(createTypedArrayList);
        return true;
    }
}
