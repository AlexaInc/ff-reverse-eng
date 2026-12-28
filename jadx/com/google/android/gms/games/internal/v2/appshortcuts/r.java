package com.google.android.gms.games.internal.v2.appshortcuts;

import X3.t;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import h4.AbstractC1537a;
import h4.S;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class r extends AbstractC1537a implements IInterface {
    r(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsService");
    }

    public final void M1(t tVar, zzs zzsVar, List list, List list2) {
        Parcel f5 = f();
        S.d(f5, tVar);
        S.c(f5, zzsVar);
        f5.writeTypedList(list);
        f5.writeTypedList(list2);
        k(3, f5);
    }

    public final void N1(t tVar, zzs zzsVar, zzj zzjVar) {
        Parcel f5 = f();
        S.d(f5, tVar);
        S.c(f5, zzsVar);
        S.c(f5, zzjVar);
        k(4, f5);
    }
}
