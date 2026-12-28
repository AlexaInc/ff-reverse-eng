package com.unity3d.player;

/* renamed from: com.unity3d.player.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RunnableC1886a implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Set f22857a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f22858b;

    /* renamed from: c, reason: collision with root package name */
    public final int f22859c;

    /* renamed from: d, reason: collision with root package name */
    public final long f22860d;

    /* renamed from: e, reason: collision with root package name */
    public final long f22861e;

    /* renamed from: f, reason: collision with root package name */
    public final int f22862f;

    /* renamed from: g, reason: collision with root package name */
    public final int f22863g;

    public RunnableC1886a(java.util.Set set, java.lang.String str, int i9, long j9, long j10, int i10, int i11) {
        this.f22857a = set;
        this.f22858b = str;
        this.f22859c = i9;
        this.f22860d = j9;
        this.f22861e = j10;
        this.f22862f = i10;
        this.f22863g = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.util.Iterator it = this.f22857a.iterator();
        while (it.hasNext()) {
            ((com.unity3d.player.IAssetPackManagerDownloadStatusCallback) it.next()).onStatusUpdate(this.f22858b, this.f22859c, this.f22860d, this.f22861e, this.f22862f, this.f22863g);
        }
    }
}
