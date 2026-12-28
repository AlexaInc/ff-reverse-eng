package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class p implements android.media.ImageReader.OnImageAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G6.u f1180a;

    public p(G6.u uVar) {
        this.f1180a = uVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(android.media.ImageReader imageReader) {
        java.util.concurrent.Semaphore semaphore = G6.u.f1195D;
        if (semaphore.tryAcquire()) {
            android.media.Image acquireNextImage = imageReader.acquireNextImage();
            if (acquireNextImage != null) {
                android.media.Image.Plane[] planes = acquireNextImage.getPlanes();
                if (acquireNextImage.getFormat() == 35 && planes != null && planes.length == 3) {
                    ((com.unity3d.player.Camera2Wrapper) this.f1180a.f1197a).a(planes[0].getBuffer(), planes[1].getBuffer(), planes[2].getBuffer(), planes[0].getRowStride(), planes[1].getRowStride(), planes[1].getPixelStride());
                } else {
                    G6.w.a(6, "Camera2: Wrong image format.");
                }
                android.media.Image image = this.f1180a.f1212p;
                if (image != null) {
                    image.close();
                }
                this.f1180a.f1212p = acquireNextImage;
            }
            semaphore.release();
        }
    }
}
