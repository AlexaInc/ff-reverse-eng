package W;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class V0 {

    /* renamed from: a, reason: collision with root package name */
    private final g f3052a;

    private static class a extends g {

        /* renamed from: a, reason: collision with root package name */
        protected final Window f3053a;

        /* renamed from: b, reason: collision with root package name */
        private final M f3054b;

        a(Window window, M m5) {
            this.f3053a = window;
            this.f3054b = m5;
        }

        private void e(int i5) {
            if (i5 == 1) {
                f(4);
            } else if (i5 == 2) {
                f(2);
            } else {
                if (i5 != 8) {
                    return;
                }
                this.f3054b.a();
            }
        }

        private void h(int i5) {
            if (i5 == 1) {
                i(4);
                j(1024);
            } else if (i5 == 2) {
                i(2);
            } else {
                if (i5 != 8) {
                    return;
                }
                this.f3054b.b();
            }
        }

        @Override // W.V0.g
        void a(int i5) {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) != 0) {
                    e(i6);
                }
            }
        }

        @Override // W.V0.g
        void d(int i5) {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) != 0) {
                    h(i6);
                }
            }
        }

        protected void f(int i5) {
            View decorView = this.f3053a.getDecorView();
            decorView.setSystemUiVisibility(i5 | decorView.getSystemUiVisibility());
        }

        protected void g(int i5) {
            this.f3053a.addFlags(i5);
        }

        protected void i(int i5) {
            View decorView = this.f3053a.getDecorView();
            decorView.setSystemUiVisibility((~i5) & decorView.getSystemUiVisibility());
        }

        protected void j(int i5) {
            this.f3053a.clearFlags(i5);
        }
    }

    private static class b extends a {
        b(Window window, M m5) {
            super(window, m5);
        }

        @Override // W.V0.g
        public void c(boolean z5) {
            if (!z5) {
                i(8192);
                return;
            }
            j(67108864);
            g(Integer.MIN_VALUE);
            f(8192);
        }
    }

    private static class c extends b {
        c(Window window, M m5) {
            super(window, m5);
        }

        @Override // W.V0.g
        public void b(boolean z5) {
            if (!z5) {
                i(16);
                return;
            }
            j(134217728);
            g(Integer.MIN_VALUE);
            f(16);
        }
    }

    private static class e extends d {
        e(Window window, V0 v02, M m5) {
            super(window, v02, m5);
        }

        e(WindowInsetsController windowInsetsController, V0 v02, M m5) {
            super(windowInsetsController, v02, m5);
        }
    }

    private static class f extends e {
        f(Window window, V0 v02, M m5) {
            super(window, v02, m5);
        }

        f(WindowInsetsController windowInsetsController, V0 v02, M m5) {
            super(windowInsetsController, v02, m5);
        }
    }

    private V0(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f3052a = new f(windowInsetsController, this, new M(windowInsetsController));
        } else {
            this.f3052a = new d(windowInsetsController, this, new M(windowInsetsController));
        }
    }

    public static V0 e(WindowInsetsController windowInsetsController) {
        return new V0(windowInsetsController);
    }

    public void a(int i5) {
        this.f3052a.a(i5);
    }

    public void b(boolean z5) {
        this.f3052a.b(z5);
    }

    public void c(boolean z5) {
        this.f3052a.c(z5);
    }

    public void d(int i5) {
        this.f3052a.d(i5);
    }

    private static class d extends g {

        /* renamed from: a, reason: collision with root package name */
        final V0 f3055a;

        /* renamed from: b, reason: collision with root package name */
        final WindowInsetsController f3056b;

        /* renamed from: c, reason: collision with root package name */
        final M f3057c;

        /* renamed from: d, reason: collision with root package name */
        private final y.i f3058d;

        /* renamed from: e, reason: collision with root package name */
        protected Window f3059e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        d(android.view.Window r2, W.V0 r3, W.M r4) {
            /*
                r1 = this;
                android.view.WindowInsetsController r0 = W.W0.a(r2)
                r1.<init>(r0, r3, r4)
                r1.f3059e = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: W.V0.d.<init>(android.view.Window, W.V0, W.M):void");
        }

        @Override // W.V0.g
        void a(int i5) {
            if ((i5 & 8) != 0) {
                this.f3057c.a();
            }
            this.f3056b.hide(i5 & (-9));
        }

        @Override // W.V0.g
        public void b(boolean z5) {
            if (z5) {
                if (this.f3059e != null) {
                    e(16);
                }
                this.f3056b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f3059e != null) {
                    f(16);
                }
                this.f3056b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // W.V0.g
        public void c(boolean z5) {
            if (z5) {
                if (this.f3059e != null) {
                    e(8192);
                }
                this.f3056b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f3059e != null) {
                    f(8192);
                }
                this.f3056b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // W.V0.g
        void d(int i5) {
            if ((i5 & 8) != 0) {
                this.f3057c.b();
            }
            this.f3056b.show(i5 & (-9));
        }

        protected void e(int i5) {
            View decorView = this.f3059e.getDecorView();
            decorView.setSystemUiVisibility(i5 | decorView.getSystemUiVisibility());
        }

        protected void f(int i5) {
            View decorView = this.f3059e.getDecorView();
            decorView.setSystemUiVisibility((~i5) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, V0 v02, M m5) {
            this.f3058d = new y.i();
            this.f3056b = windowInsetsController;
            this.f3055a = v02;
            this.f3057c = m5;
        }
    }

    public V0(Window window, View view) {
        M m5 = new M(view);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            this.f3052a = new f(window, this, m5);
            return;
        }
        if (i5 >= 30) {
            this.f3052a = new d(window, this, m5);
            return;
        }
        if (i5 >= 26) {
            this.f3052a = new c(window, m5);
        } else if (i5 >= 23) {
            this.f3052a = new b(window, m5);
        } else {
            this.f3052a = new a(window, m5);
        }
    }

    private static class g {
        g() {
        }

        abstract void a(int i5);

        abstract void d(int i5);

        public void b(boolean z5) {
        }

        public void c(boolean z5) {
        }
    }
}
