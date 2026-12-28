package c;

/* renamed from: c.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RunnableC0925c implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12187a;

    public RunnableC0925c(c.C0922a0 c0922a0) {
        this.f12187a = c0922a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.C0922a0 c0922a0 = this.f12187a;
        if (c0922a0.f12174b == null) {
            c0922a0.f12174b = new android.widget.FrameLayout(this.f12187a.f12173a);
            c.C0922a0 c0922a02 = this.f12187a;
            c0922a02.f12173a.addContentView(c0922a02.f12174b, new android.widget.FrameLayout.LayoutParams(-1, -1));
            this.f12187a.f12174b.setVisibility(4);
        }
    }
}
