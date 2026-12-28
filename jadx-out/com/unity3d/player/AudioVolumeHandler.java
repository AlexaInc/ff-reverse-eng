package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class AudioVolumeHandler implements G6.InterfaceC0485f {

    /* renamed from: a, reason: collision with root package name */
    public G6.C0487h f22836a;

    public AudioVolumeHandler(android.content.Context context) {
        G6.C0487h c0487h = new G6.C0487h(context);
        this.f22836a = c0487h;
        c0487h.f1165c = new G6.C0483d(new android.os.Handler(android.os.Looper.getMainLooper()), c0487h.f1164b, this);
        context.getContentResolver().registerContentObserver(android.provider.Settings.System.CONTENT_URI, true, c0487h.f1165c);
    }

    @Override // G6.InterfaceC0485f
    public final native void onAudioVolumeChanged(int i9);
}
