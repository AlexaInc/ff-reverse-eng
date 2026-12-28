package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l extends android.hardware.camera2.CameraCaptureSession.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G6.u f1176a;

    public l(G6.u uVar) {
        this.f1176a = uVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(android.hardware.camera2.CameraCaptureSession cameraCaptureSession) {
        G6.w.a(6, "Camera2: CaptureSession configuration failed.");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(android.hardware.camera2.CameraCaptureSession cameraCaptureSession) {
        G6.u uVar = this.f1176a;
        if (uVar.f1198b == null) {
            return;
        }
        synchronized (uVar.f1215s) {
            G6.u uVar2 = this.f1176a;
            uVar2.f1214r = cameraCaptureSession;
            try {
                try {
                    uVar2.f1213q = uVar2.f1198b.createCaptureRequest(1);
                    G6.u uVar3 = this.f1176a;
                    uVar3.f1213q.addTarget(uVar3.f1218v);
                    G6.u uVar4 = this.f1176a;
                    uVar4.f1213q.set(android.hardware.camera2.CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, uVar4.f1210n);
                    this.f1176a.n();
                } catch (android.hardware.camera2.CameraAccessException e9) {
                    G6.w.a(6, "Camera2: CameraAccessException " + e9);
                }
            } catch (java.lang.IllegalStateException e10) {
                G6.w.a(6, "Camera2: IllegalStateException " + e10);
            }
        }
    }
}
