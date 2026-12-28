package X3;

import android.content.Intent;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.internal.v2.appshortcuts.zzh;
import h4.AbstractBinderC1569q;
import h4.S;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class s extends AbstractBinderC1569q implements t {
    public s() {
        super("com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsServiceCallback");
    }

    @Override // h4.AbstractBinderC1569q
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 1) {
            Status status = (Status) S.a(parcel, Status.CREATOR);
            S.b(parcel);
            o(status);
        } else if (i5 == 2) {
            zzh zzhVar = (zzh) S.a(parcel, zzh.CREATOR);
            S.b(parcel);
            z1(zzhVar);
        } else {
            if (i5 != 3) {
                return false;
            }
            Intent intent = (Intent) S.a(parcel, Intent.CREATOR);
            S.b(parcel);
            Y0(intent);
        }
        return true;
    }
}
