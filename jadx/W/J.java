package W;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    private final View f3035a;

    /* renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f3036b;

    /* renamed from: c, reason: collision with root package name */
    private final Runnable f3037c;

    private J(View view, Runnable runnable) {
        this.f3035a = view;
        this.f3036b = view.getViewTreeObserver();
        this.f3037c = runnable;
    }

    public static J a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        J j5 = new J(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(j5);
        view.addOnAttachStateChangeListener(j5);
        return j5;
    }

    public void b() {
        if (this.f3036b.isAlive()) {
            this.f3036b.removeOnPreDrawListener(this);
        } else {
            this.f3035a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f3035a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f3037c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3036b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
