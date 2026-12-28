package com.google.androidgamesdk;

import W4.b;
import W4.c;
import android.view.Choreographer;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ChoreographerCallback implements Choreographer.FrameCallback {
    private static final String LOG_TAG = "ChoreographerCallback";
    private long mCookie;
    private c mLooper;

    public ChoreographerCallback(long j5) {
        this.mCookie = j5;
        c cVar = new c();
        this.mLooper = cVar;
        cVar.start();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j5) {
        nOnChoreographer(this.mCookie, j5);
    }

    public native void nOnChoreographer(long j5, long j6);

    public void postFrameCallback() {
        this.mLooper.f3319a.post(new b(this));
    }

    public void postFrameCallbackDelayed(long j5) {
        Choreographer.getInstance().postFrameCallbackDelayed(this, j5);
    }

    public void terminate() {
        this.mLooper.f3319a.getLooper().quit();
    }
}
