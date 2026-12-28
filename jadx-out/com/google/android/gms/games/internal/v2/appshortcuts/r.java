package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class r extends h4.AbstractC2031a implements android.os.IInterface {
    r(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsService");
    }

    public final void M1(X3.t tVar, com.google.android.gms.games.internal.v2.appshortcuts.zzs zzsVar, java.util.List list, java.util.List list2) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, tVar);
        h4.S.c(f9, zzsVar);
        f9.writeTypedList(list);
        f9.writeTypedList(list2);
        k(3, f9);
    }

    public final void N1(X3.t tVar, com.google.android.gms.games.internal.v2.appshortcuts.zzs zzsVar, com.google.android.gms.games.internal.v2.appshortcuts.zzj zzjVar) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, tVar);
        h4.S.c(f9, zzsVar);
        h4.S.c(f9, zzjVar);
        k(4, f9);
    }
}
