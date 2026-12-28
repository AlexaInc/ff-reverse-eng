package c;

import android.view.KeyEvent;

/* renamed from: c.z0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0625z0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0 f9260a;

    public RunnableC0625z0(C0 c02) {
        this.f9260a = c02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9260a.f9075a.f9088a.f9136b.dispatchKeyEvent(new KeyEvent(0, 4));
        this.f9260a.f9075a.f9088a.f9136b.dispatchKeyEvent(new KeyEvent(1, 4));
    }
}
