package r4;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* renamed from: r4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2332g extends com.google.android.gms.internal.measurement.O implements InterfaceC2334i {
    C2332g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // r4.InterfaceC2334i
    public final void h1(List list) {
        Parcel f5 = f();
        f5.writeTypedList(list);
        M1(2, f5);
    }
}
