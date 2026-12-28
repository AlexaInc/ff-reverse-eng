package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n extends android.hardware.camera2.CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G6.u f1178a;

    public n(G6.u uVar) {
        this.f1178a = uVar;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(android.hardware.camera2.CameraDevice cameraDevice) {
        G6.u.f1195D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(android.hardware.camera2.CameraDevice cameraDevice) {
        G6.w.a(5, "Camera2: CameraDevice disconnected.");
        this.f1178a.c(cameraDevice);
        G6.u.f1195D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(android.hardware.camera2.CameraDevice cameraDevice, int i9) {
        G6.w.a(6, "Camera2: Error opeining CameraDevice " + i9);
        this.f1178a.c(cameraDevice);
        G6.u.f1195D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(android.hardware.camera2.CameraDevice cameraDevice) {
        this.f1178a.f1198b = cameraDevice;
        G6.u.f1195D.release();
    }
}
