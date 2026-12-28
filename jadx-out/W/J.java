package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class J implements android.view.View.OnAttachStateChangeListener, android.view.ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    private final android.view.View f5179a;

    /* renamed from: b, reason: collision with root package name */
    private android.view.ViewTreeObserver f5180b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Runnable f5181c;

    private J(android.view.View view, java.lang.Runnable runnable) {
        this.f5179a = view;
        this.f5180b = view.getViewTreeObserver();
        this.f5181c = runnable;
    }

    public static W.J a(android.view.View view, java.lang.Runnable runnable) {
        if (view == null) {
            throw new java.lang.NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new java.lang.NullPointerException("runnable == null");
        }
        W.J j9 = new W.J(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(j9);
        view.addOnAttachStateChangeListener(j9);
        return j9;
    }

    public void b() {
        if (this.f5180b.isAlive()) {
            this.f5180b.removeOnPreDrawListener(this);
        } else {
            this.f5179a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f5179a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f5181c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View view) {
        this.f5180b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View view) {
        b();
    }
}
