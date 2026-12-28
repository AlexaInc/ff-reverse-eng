package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Camera2Wrapper implements G6.v {

    /* renamed from: a, reason: collision with root package name */
    public final android.content.Context f22837a;

    /* renamed from: b, reason: collision with root package name */
    public G6.u f22838b = null;

    public Camera2Wrapper(android.content.Context context) {
        this.f22837a = context;
        initCamera2Jni();
    }

    private final native void deinitCamera2Jni();

    private final native void initCamera2Jni();

    private final native void nativeFrameReady(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, int i9, int i10, int i11);

    private final native void nativeSurfaceTextureReady(java.lang.Object obj);

    public final void a() {
        deinitCamera2Jni();
        closeCamera2();
    }

    public void closeCamera2() {
        G6.u uVar = this.f22838b;
        if (uVar != null) {
            uVar.b();
        }
        this.f22838b = null;
    }

    public int getCamera2Count() {
        return G6.u.f(this.f22837a).length;
    }

    public int getCamera2FocalLengthEquivalent(int i9) {
        return G6.u.a(this.f22837a, i9);
    }

    public int[] getCamera2Resolutions(int i9) {
        return G6.u.i(this.f22837a, i9);
    }

    public int getCamera2SensorOrientation(int i9) {
        return G6.u.j(this.f22837a, i9);
    }

    public android.graphics.Rect getFrameSizeCamera2() {
        G6.u uVar = this.f22838b;
        return uVar != null ? uVar.f1201e : new android.graphics.Rect();
    }

    public boolean initializeCamera2(int i9, int i10, int i11, int i12, int i13, android.view.Surface surface) {
        if (this.f22838b != null || com.unity3d.player.UnityPlayer.currentActivity == null) {
            return false;
        }
        G6.u uVar = new G6.u(this);
        this.f22838b = uVar;
        return uVar.e(this.f22837a, i9, i10, i11, i12, i13, surface);
    }

    public boolean isCamera2AutoFocusPointSupported(int i9) {
        return G6.u.m(this.f22837a, i9);
    }

    public boolean isCamera2FrontFacing(int i9) {
        return G6.u.o(this.f22837a, i9);
    }

    public void pauseCamera2() {
        G6.u uVar = this.f22838b;
        if (uVar != null) {
            uVar.k();
        }
    }

    public boolean setAutoFocusPoint(float f9, float f10) {
        G6.u uVar = this.f22838b;
        if (uVar != null && uVar.f1204h > 0) {
            if (!uVar.f1209m) {
                uVar.f1205i = f9;
                uVar.f1206j = f10;
                synchronized (uVar.f1215s) {
                    try {
                        if (uVar.f1214r != null && uVar.f1196A != 2) {
                            uVar.l();
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                return true;
            }
            G6.w.a(5, "Camera2: Setting manual focus point already started.");
        }
        return false;
    }

    public void startCamera2() {
        G6.u uVar = this.f22838b;
        if (uVar != null) {
            uVar.p();
        }
    }

    public void stopCamera2() {
        G6.u uVar = this.f22838b;
        if (uVar != null) {
            uVar.q();
        }
    }

    public final void a(java.nio.ByteBuffer byteBuffer, java.nio.ByteBuffer byteBuffer2, java.nio.ByteBuffer byteBuffer3, int i9, int i10, int i11) {
        nativeFrameReady(byteBuffer, byteBuffer2, byteBuffer3, i9, i10, i11);
    }

    public final void a(java.lang.Object obj) {
        nativeSurfaceTextureReady(obj);
    }
}
