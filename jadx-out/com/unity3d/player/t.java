package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class t implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.unity3d.player.v f22984a;

    public t(com.unity3d.player.v vVar) {
        this.f22984a = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22984a.f22972c.requestFocus();
        this.f22984a.f();
    }
}
