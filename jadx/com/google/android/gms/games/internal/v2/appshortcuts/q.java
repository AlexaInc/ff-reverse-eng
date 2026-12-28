package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AbstractC0817c;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class q extends AbstractC0817c {
    public q(Context context, Looper looper, C2539d c2539d, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
        super(context, looper, 1, c2539d, interfaceC2478e, interfaceC2483j);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.games.internal.appshortcuts.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final boolean j() {
        return false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsService");
        return queryLocalInterface instanceof r ? (r) queryLocalInterface : new r(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final Feature[] v() {
        return new Feature[]{T3.m.f2563g};
    }
}
