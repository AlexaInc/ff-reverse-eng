package W;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    private final c f3041a;

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends c {

        /* renamed from: a, reason: collision with root package name */
        private final View f3042a;

        a(View view) {
            this.f3042a = view;
        }

        @Override // W.M.c
        void a() {
            View view = this.f3042a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f3042a.getWindowToken(), 0);
            }
        }

        @Override // W.M.c
        void b() {
            final View view = this.f3042a;
            if (view == null) {
                return;
            }
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
            } else {
                view = view.getRootView().findFocus();
            }
            if (view == null) {
                view = this.f3042a.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new Runnable() { // from class: W.L
                @Override // java.lang.Runnable
                public final void run() {
                    ((InputMethodManager) r0.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    private static class c {
        c() {
        }

        abstract void a();

        abstract void b();
    }

    public M(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3041a = new b(view);
        } else {
            this.f3041a = new a(view);
        }
    }

    public void a() {
        this.f3041a.a();
    }

    public void b() {
        this.f3041a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends a {

        /* renamed from: b, reason: collision with root package name */
        private View f3043b;

        /* renamed from: c, reason: collision with root package name */
        private WindowInsetsController f3044c;

        b(View view) {
            super(view);
            this.f3043b = view;
        }

        @Override // W.M.a, W.M.c
        void a() {
            int ime;
            View view;
            WindowInsetsController windowInsetsController = this.f3044c;
            if (windowInsetsController == null) {
                View view2 = this.f3043b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: W.T
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i5) {
                    atomicBoolean.set((r2 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f3043b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f3043b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            ime = WindowInsets.Type.ime();
            windowInsetsController.hide(ime);
        }

        @Override // W.M.a, W.M.c
        void b() {
            int ime;
            View view = this.f3043b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f3044c;
            if (windowInsetsController == null) {
                View view2 = this.f3043b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                ime = WindowInsets.Type.ime();
                windowInsetsController.show(ime);
            }
            super.b();
        }

        b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f3044c = windowInsetsController;
        }
    }

    M(WindowInsetsController windowInsetsController) {
        this.f3041a = new b(windowInsetsController);
    }
}
