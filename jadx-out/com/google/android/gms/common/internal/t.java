package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class t extends z3.M {

    /* renamed from: g, reason: collision with root package name */
    private com.google.android.gms.common.internal.AbstractC1176b f16002g;

    /* renamed from: h, reason: collision with root package name */
    private final int f16003h;

    public t(com.google.android.gms.common.internal.AbstractC1176b abstractC1176b, int i9) {
        this.f16002g = abstractC1176b;
        this.f16003h = i9;
    }

    @Override // z3.InterfaceC3514f
    public final void G0(int i9, android.os.IBinder iBinder, com.google.android.gms.common.internal.zzj zzjVar) {
        com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f16002g;
        z3.AbstractC3519k.m(abstractC1176b, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        z3.AbstractC3519k.l(zzjVar);
        abstractC1176b.W(zzjVar);
        y0(i9, iBinder, zzjVar.f16023a);
    }

    @Override // z3.InterfaceC3514f
    public final void W(int i9, android.os.Bundle bundle) {
        android.util.Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new java.lang.Exception());
    }

    @Override // z3.InterfaceC3514f
    public final void y0(int i9, android.os.IBinder iBinder, android.os.Bundle bundle) {
        z3.AbstractC3519k.m(this.f16002g, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f16002g.N(i9, iBinder, bundle, this.f16003h);
        this.f16002g = null;
    }
}
