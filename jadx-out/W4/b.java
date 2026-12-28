package W4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.androidgamesdk.ChoreographerCallback f5462a;

    public b(com.google.androidgamesdk.ChoreographerCallback choreographerCallback) {
        this.f5462a = choreographerCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.view.Choreographer.getInstance().postFrameCallback(this.f5462a);
    }
}
