package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import z3.AbstractC2546k;
import z3.M;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t extends M {

    /* renamed from: g, reason: collision with root package name */
    private AbstractC0816b f12919g;

    /* renamed from: h, reason: collision with root package name */
    private final int f12920h;

    public t(AbstractC0816b abstractC0816b, int i5) {
        this.f12919g = abstractC0816b;
        this.f12920h = i5;
    }

    @Override // z3.InterfaceC2541f
    public final void G0(int i5, IBinder iBinder, zzj zzjVar) {
        AbstractC0816b abstractC0816b = this.f12919g;
        AbstractC2546k.m(abstractC0816b, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        AbstractC2546k.l(zzjVar);
        abstractC0816b.W(zzjVar);
        y0(i5, iBinder, zzjVar.f12940a);
    }

    @Override // z3.InterfaceC2541f
    public final void W(int i5, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // z3.InterfaceC2541f
    public final void y0(int i5, IBinder iBinder, Bundle bundle) {
        AbstractC2546k.m(this.f12919g, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f12919g.N(i5, iBinder, bundle, this.f12920h);
        this.f12919g = null;
    }
}
