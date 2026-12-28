package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    private final W.M.c f5185a;

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends W.M.c {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.View f5186a;

        a(android.view.View view) {
            this.f5186a = view;
        }

        @Override // W.M.c
        void a() {
            android.view.View view = this.f5186a;
            if (view != null) {
                ((android.view.inputmethod.InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f5186a.getWindowToken(), 0);
            }
        }

        @Override // W.M.c
        void b() {
            final android.view.View view = this.f5186a;
            if (view == null) {
                return;
            }
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
            } else {
                view = view.getRootView().findFocus();
            }
            if (view == null) {
                view = this.f5186a.getRootView().findViewById(android.R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new java.lang.Runnable() { // from class: W.L
                @Override // java.lang.Runnable
                public final void run() {
                    ((android.view.inputmethod.InputMethodManager) r0.getContext().getSystemService("input_method")).showSoftInput(view, 0);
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

    public M(android.view.View view) {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            this.f5185a = new W.M.b(view);
        } else {
            this.f5185a = new W.M.a(view);
        }
    }

    public void a() {
        this.f5185a.a();
    }

    public void b() {
        this.f5185a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends W.M.a {

        /* renamed from: b, reason: collision with root package name */
        private android.view.View f5187b;

        /* renamed from: c, reason: collision with root package name */
        private android.view.WindowInsetsController f5188c;

        b(android.view.View view) {
            super(view);
            this.f5187b = view;
        }

        @Override // W.M.a, W.M.c
        void a() {
            int ime;
            android.view.View view;
            android.view.WindowInsetsController windowInsetsController = this.f5188c;
            if (windowInsetsController == null) {
                android.view.View view2 = this.f5187b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.a();
                return;
            }
            final java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
            android.view.WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new android.view.WindowInsetsController.OnControllableInsetsChangedListener() { // from class: W.T
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(android.view.WindowInsetsController windowInsetsController2, int i9) {
                    atomicBoolean.set((r2 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f5187b) != null) {
                ((android.view.inputmethod.InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f5187b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            ime = android.view.WindowInsets.Type.ime();
            windowInsetsController.hide(ime);
        }

        @Override // W.M.a, W.M.c
        void b() {
            int ime;
            android.view.View view = this.f5187b;
            if (view != null && android.os.Build.VERSION.SDK_INT < 33) {
                ((android.view.inputmethod.InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            android.view.WindowInsetsController windowInsetsController = this.f5188c;
            if (windowInsetsController == null) {
                android.view.View view2 = this.f5187b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                ime = android.view.WindowInsets.Type.ime();
                windowInsetsController.show(ime);
            }
            super.b();
        }

        b(android.view.WindowInsetsController windowInsetsController) {
            super(null);
            this.f5188c = windowInsetsController;
        }
    }

    M(android.view.WindowInsetsController windowInsetsController) {
        this.f5185a = new W.M.b(windowInsetsController);
    }
}
