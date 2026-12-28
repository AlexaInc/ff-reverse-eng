package h4;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: h4.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1555j extends AbstractC1537a implements InterfaceC1559l {
    C1555j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.recall.IRecallService");
    }

    @Override // h4.InterfaceC1559l
    public final void C1(InterfaceC1553i interfaceC1553i, String str) {
        Parcel f5 = f();
        S.d(f5, interfaceC1553i);
        f5.writeString("unusedServerClientId");
        k(2, f5);
    }
}
