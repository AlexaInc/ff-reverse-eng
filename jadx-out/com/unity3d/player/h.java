package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static com.unity3d.player.h f22926d;

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.play.core.assetpacks.AssetPackManager f22927a;

    /* renamed from: b, reason: collision with root package name */
    public final java.util.HashSet f22928b;

    /* renamed from: c, reason: collision with root package name */
    public com.unity3d.player.C1887b f22929c;

    public h(android.content.Context context) {
        if (f22926d != null) {
            throw new java.lang.RuntimeException("AssetPackManagerWrapper should be created only once. Use getInstance() instead.");
        }
        this.f22927a = com.google.android.play.core.assetpacks.AssetPackManagerFactory.getInstance(context);
        this.f22928b = new java.util.HashSet();
    }
}
