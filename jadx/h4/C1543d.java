package h4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.games_v2.zzy;

/* renamed from: h4.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1543d extends AbstractC1537a implements IInterface {
    C1543d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.connect.IGamesConnectService");
    }

    public final void M1(InterfaceC1541c interfaceC1541c, zzy zzyVar) {
        Parcel f5 = f();
        S.d(f5, interfaceC1541c);
        S.c(f5, zzyVar);
        k(2, f5);
    }
}
