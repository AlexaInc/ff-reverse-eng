package h4;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.games_v2.zzaa;

/* renamed from: h4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC1539b extends AbstractBinderC1569q implements InterfaceC1541c {
    public AbstractBinderC1539b() {
        super("com.google.android.gms.games.internal.connect.IGamesConnectCallbacks");
    }

    @Override // h4.AbstractBinderC1569q
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 != 2) {
            return false;
        }
        Status status = (Status) S.a(parcel, Status.CREATOR);
        zzaa zzaaVar = (zzaa) S.a(parcel, zzaa.CREATOR);
        S.b(parcel);
        v1(status, zzaaVar);
        return true;
    }
}
