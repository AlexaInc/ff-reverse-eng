package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class G extends android.database.ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final com.unity3d.player.OrientationLockListener f1118a;

    public G(android.os.Handler handler, com.unity3d.player.OrientationLockListener orientationLockListener) {
        super(handler);
        this.f1118a = orientationLockListener;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z9) {
        com.unity3d.player.OrientationLockListener orientationLockListener = this.f1118a;
        if (orientationLockListener != null) {
            orientationLockListener.nativeUpdateOrientationLockState(android.provider.Settings.System.getInt(orientationLockListener.f22850b.getContentResolver(), "accelerometer_rotation", 0));
        }
    }
}
