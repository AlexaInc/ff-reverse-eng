package c;

import android.widget.FrameLayout;

/* renamed from: c.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0579c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9195a;

    public RunnableC0579c(C0576a0 c0576a0) {
        this.f9195a = c0576a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0576a0 c0576a0 = this.f9195a;
        if (c0576a0.f9182b == null) {
            c0576a0.f9182b = new FrameLayout(this.f9195a.f9181a);
            C0576a0 c0576a02 = this.f9195a;
            c0576a02.f9181a.addContentView(c0576a02.f9182b, new FrameLayout.LayoutParams(-1, -1));
            this.f9195a.f9182b.setVisibility(4);
        }
    }
}
