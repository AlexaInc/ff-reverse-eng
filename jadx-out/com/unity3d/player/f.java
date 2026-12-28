package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class f implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final com.unity3d.player.IAssetPackManagerStatusQueryCallback f22904a;

    /* renamed from: b, reason: collision with root package name */
    public final long f22905b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.String[] f22906c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f22907d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f22908e;

    public f(com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback, long j9, java.lang.String[] strArr, int[] iArr, int[] iArr2) {
        this.f22904a = iAssetPackManagerStatusQueryCallback;
        this.f22905b = j9;
        this.f22906c = strArr;
        this.f22907d = iArr;
        this.f22908e = iArr2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22904a.onStatusResult(this.f22905b, this.f22906c, this.f22907d, this.f22908e);
    }
}
