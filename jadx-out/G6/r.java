package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class r implements android.graphics.SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G6.u f1182a;

    public r(G6.u uVar) {
        this.f1182a = uVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(android.graphics.SurfaceTexture surfaceTexture) {
        ((com.unity3d.player.Camera2Wrapper) this.f1182a.f1197a).a(surfaceTexture);
    }
}
