package com.google.android.gms.common.moduleinstall.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AbstractC0817c;
import d4.h;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d extends AbstractC0817c {
    protected d(Context context, Looper looper, C2539d c2539d, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
        super(context, looper, 308, c2539d, interfaceC2478e, interfaceC2483j);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof a ? (a) queryLocalInterface : new a(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final Feature[] v() {
        return h.f18378b;
    }
}
