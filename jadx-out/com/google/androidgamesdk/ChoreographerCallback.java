package com.google.androidgamesdk;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ChoreographerCallback implements android.view.Choreographer.FrameCallback {
    private static final java.lang.String LOG_TAG = "ChoreographerCallback";
    private long mCookie;
    private W4.c mLooper;

    public ChoreographerCallback(long j9) {
        this.mCookie = j9;
        W4.c cVar = new W4.c();
        this.mLooper = cVar;
        cVar.start();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j9) {
        nOnChoreographer(this.mCookie, j9);
    }

    public native void nOnChoreographer(long j9, long j10);

    public void postFrameCallback() {
        this.mLooper.f5463a.post(new W4.b(this));
    }

    public void postFrameCallbackDelayed(long j9) {
        android.view.Choreographer.getInstance().postFrameCallbackDelayed(this, j9);
    }

    public void terminate() {
        this.mLooper.f5463a.getLooper().quit();
    }
}
