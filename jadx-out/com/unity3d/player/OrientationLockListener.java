package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class OrientationLockListener {

    /* renamed from: a, reason: collision with root package name */
    public G6.H f22849a;

    /* renamed from: b, reason: collision with root package name */
    public final android.content.Context f22850b;

    public OrientationLockListener(android.content.Context context) {
        this.f22850b = context;
        this.f22849a = new G6.H(context);
        nativeUpdateOrientationLockState(android.provider.Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0));
        G6.H h9 = this.f22849a;
        h9.getClass();
        h9.f1120b = new G6.G(new android.os.Handler(android.os.Looper.getMainLooper()), this);
        h9.f1119a.getContentResolver().registerContentObserver(android.provider.Settings.System.getUriFor("accelerometer_rotation"), true, h9.f1120b);
    }

    public final native void nativeUpdateOrientationLockState(int i9);
}
