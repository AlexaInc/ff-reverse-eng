package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class k implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String[] f22941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.unity3d.player.PermissionFragment f22942b;

    public k(com.unity3d.player.PermissionFragment permissionFragment, java.lang.String[] strArr) {
        this.f22942b = permissionFragment;
        this.f22941a = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22942b.reportAllDenied(this.f22941a);
    }
}
