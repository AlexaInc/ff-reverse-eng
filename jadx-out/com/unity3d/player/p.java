package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class p implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f22965a;

    /* renamed from: b, reason: collision with root package name */
    public final long f22966b;

    public p(long j9, long j10) {
        this.f22965a = j9;
        this.f22966b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (com.unity3d.player.ReflectionHelper.beginProxyCall(this.f22965a)) {
            try {
                com.unity3d.player.ReflectionHelper.nativeProxyFinalize(this.f22966b);
            } finally {
                com.unity3d.player.ReflectionHelper.endProxyCall();
            }
        }
    }
}
