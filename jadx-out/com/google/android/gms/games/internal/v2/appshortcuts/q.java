package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
final class q extends com.google.android.gms.common.internal.AbstractC1177c {
    public q(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, x3.InterfaceC3422e interfaceC3422e, x3.InterfaceC3427j interfaceC3427j) {
        super(context, looper, 1, c3512d, interfaceC3422e, interfaceC3427j);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String E() {
        return "com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String F() {
        return "com.google.android.gms.games.internal.appshortcuts.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final boolean j() {
        return false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final /* synthetic */ android.os.IInterface s(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsService");
        return queryLocalInterface instanceof com.google.android.gms.games.internal.v2.appshortcuts.r ? (com.google.android.gms.games.internal.v2.appshortcuts.r) queryLocalInterface : new com.google.android.gms.games.internal.v2.appshortcuts.r(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final com.google.android.gms.common.Feature[] v() {
        return new com.google.android.gms.common.Feature[]{T3.m.f4354g};
    }
}
