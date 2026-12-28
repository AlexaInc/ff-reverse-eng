package com.google.android.gms.common.moduleinstall.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d extends com.google.android.gms.common.internal.AbstractC1177c {
    protected d(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, x3.InterfaceC3422e interfaceC3422e, x3.InterfaceC3427j interfaceC3427j) {
        super(context, looper, 308, c3512d, interfaceC3422e, interfaceC3427j);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String E() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String F() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final /* synthetic */ android.os.IInterface s(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof com.google.android.gms.common.moduleinstall.internal.a ? (com.google.android.gms.common.moduleinstall.internal.a) queryLocalInterface : new com.google.android.gms.common.moduleinstall.internal.a(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final com.google.android.gms.common.Feature[] v() {
        return d4.h.f23319b;
    }
}
