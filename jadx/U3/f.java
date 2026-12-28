package U3;

import android.os.Parcel;
import com.google.android.gms.internal.games_v2.zzan;
import h4.AbstractBinderC1569q;
import h4.S;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f extends AbstractBinderC1569q implements g {
    public f() {
        super("com.google.android.gms.games.internal.IGamesClient");
    }

    @Override // h4.AbstractBinderC1569q
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 != 1001) {
            return false;
        }
        zzan zzb = zzb();
        parcel2.writeNoException();
        int i7 = S.f19157b;
        parcel2.writeInt(1);
        zzb.writeToParcel(parcel2, 1);
        return true;
    }
}
