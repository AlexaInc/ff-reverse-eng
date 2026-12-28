package G6;

/* renamed from: G6.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0483d extends android.database.ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final com.unity3d.player.AudioVolumeHandler f1132a;

    /* renamed from: b, reason: collision with root package name */
    public final android.media.AudioManager f1133b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1134c;

    /* renamed from: d, reason: collision with root package name */
    public int f1135d;

    public C0483d(android.os.Handler handler, android.media.AudioManager audioManager, com.unity3d.player.AudioVolumeHandler audioVolumeHandler) {
        super(handler);
        this.f1133b = audioManager;
        this.f1134c = 3;
        this.f1132a = audioVolumeHandler;
        this.f1135d = audioManager.getStreamVolume(3);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z9, android.net.Uri uri) {
        int streamVolume;
        android.media.AudioManager audioManager = this.f1133b;
        if (audioManager == null || this.f1132a == null || (streamVolume = audioManager.getStreamVolume(this.f1134c)) == this.f1135d) {
            return;
        }
        this.f1135d = streamVolume;
        this.f1132a.onAudioVolumeChanged(streamVolume);
    }
}
