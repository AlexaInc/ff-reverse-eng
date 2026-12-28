package h4;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.games_v2.zzau;

/* renamed from: h4.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC1551h extends AbstractBinderC1569q implements InterfaceC1553i {
    public AbstractBinderC1551h() {
        super("com.google.android.gms.games.internal.recall.IRecallCallbacks");
    }

    @Override // h4.AbstractBinderC1569q
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 2) {
            zzau zzauVar = (zzau) S.a(parcel, zzau.CREATOR);
            S.b(parcel);
            w(zzauVar);
            return true;
        }
        if (i5 != 3) {
            return false;
        }
        Status status = (Status) S.a(parcel, Status.CREATOR);
        S.b(parcel);
        W0(status);
        return true;
    }
}
