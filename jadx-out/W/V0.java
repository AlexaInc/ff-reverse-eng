package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class V0 {

    /* renamed from: a, reason: collision with root package name */
    private final W.V0.g f5196a;

    private static class a extends W.V0.g {

        /* renamed from: a, reason: collision with root package name */
        protected final android.view.Window f5197a;

        /* renamed from: b, reason: collision with root package name */
        private final W.M f5198b;

        a(android.view.Window window, W.M m9) {
            this.f5197a = window;
            this.f5198b = m9;
        }

        private void e(int i9) {
            if (i9 == 1) {
                f(4);
            } else if (i9 == 2) {
                f(2);
            } else {
                if (i9 != 8) {
                    return;
                }
                this.f5198b.a();
            }
        }

        private void h(int i9) {
            if (i9 == 1) {
                i(4);
                j(1024);
            } else if (i9 == 2) {
                i(2);
            } else {
                if (i9 != 8) {
                    return;
                }
                this.f5198b.b();
            }
        }

        @Override // W.V0.g
        void a(int i9) {
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                if ((i9 & i10) != 0) {
                    e(i10);
                }
            }
        }

        @Override // W.V0.g
        void d(int i9) {
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                if ((i9 & i10) != 0) {
                    h(i10);
                }
            }
        }

        protected void f(int i9) {
            android.view.View decorView = this.f5197a.getDecorView();
            decorView.setSystemUiVisibility(i9 | decorView.getSystemUiVisibility());
        }

        protected void g(int i9) {
            this.f5197a.addFlags(i9);
        }

        protected void i(int i9) {
            android.view.View decorView = this.f5197a.getDecorView();
            decorView.setSystemUiVisibility((~i9) & decorView.getSystemUiVisibility());
        }

        protected void j(int i9) {
            this.f5197a.clearFlags(i9);
        }
    }

    private static class b extends W.V0.a {
        b(android.view.Window window, W.M m9) {
            super(window, m9);
        }

        @Override // W.V0.g
        public void c(boolean z9) {
            if (!z9) {
                i(8192);
                return;
            }
            j(67108864);
            g(Integer.MIN_VALUE);
            f(8192);
        }
    }

    private static class c extends W.V0.b {
        c(android.view.Window window, W.M m9) {
            super(window, m9);
        }

        @Override // W.V0.g
        public void b(boolean z9) {
            if (!z9) {
                i(16);
                return;
            }
            j(134217728);
            g(Integer.MIN_VALUE);
            f(16);
        }
    }

    private static class e extends W.V0.d {
        e(android.view.Window window, W.V0 v02, W.M m9) {
            super(window, v02, m9);
        }

        e(android.view.WindowInsetsController windowInsetsController, W.V0 v02, W.M m9) {
            super(windowInsetsController, v02, m9);
        }
    }

    private static class f extends W.V0.e {
        f(android.view.Window window, W.V0 v02, W.M m9) {
            super(window, v02, m9);
        }

        f(android.view.WindowInsetsController windowInsetsController, W.V0 v02, W.M m9) {
            super(windowInsetsController, v02, m9);
        }
    }

    private V0(android.view.WindowInsetsController windowInsetsController) {
        if (android.os.Build.VERSION.SDK_INT >= 35) {
            this.f5196a = new W.V0.f(windowInsetsController, this, new W.M(windowInsetsController));
        } else {
            this.f5196a = new W.V0.d(windowInsetsController, this, new W.M(windowInsetsController));
        }
    }

    public static W.V0 e(android.view.WindowInsetsController windowInsetsController) {
        return new W.V0(windowInsetsController);
    }

    public void a(int i9) {
        this.f5196a.a(i9);
    }

    public void b(boolean z9) {
        this.f5196a.b(z9);
    }

    public void c(boolean z9) {
        this.f5196a.c(z9);
    }

    public void d(int i9) {
        this.f5196a.d(i9);
    }

    private static class d extends W.V0.g {

        /* renamed from: a, reason: collision with root package name */
        final W.V0 f5199a;

        /* renamed from: b, reason: collision with root package name */
        final android.view.WindowInsetsController f5200b;

        /* renamed from: c, reason: collision with root package name */
        final W.M f5201c;

        /* renamed from: d, reason: collision with root package name */
        private final y.i f5202d;

        /* renamed from: e, reason: collision with root package name */
        protected android.view.Window f5203e;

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
                r1.f5203e = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: W.V0.d.<init>(android.view.Window, W.V0, W.M):void");
        }

        @Override // W.V0.g
        void a(int i9) {
            if ((i9 & 8) != 0) {
                this.f5201c.a();
            }
            this.f5200b.hide(i9 & (-9));
        }

        @Override // W.V0.g
        public void b(boolean z9) {
            if (z9) {
                if (this.f5203e != null) {
                    e(16);
                }
                this.f5200b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f5203e != null) {
                    f(16);
                }
                this.f5200b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // W.V0.g
        public void c(boolean z9) {
            if (z9) {
                if (this.f5203e != null) {
                    e(8192);
                }
                this.f5200b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f5203e != null) {
                    f(8192);
                }
                this.f5200b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // W.V0.g
        void d(int i9) {
            if ((i9 & 8) != 0) {
                this.f5201c.b();
            }
            this.f5200b.show(i9 & (-9));
        }

        protected void e(int i9) {
            android.view.View decorView = this.f5203e.getDecorView();
            decorView.setSystemUiVisibility(i9 | decorView.getSystemUiVisibility());
        }

        protected void f(int i9) {
            android.view.View decorView = this.f5203e.getDecorView();
            decorView.setSystemUiVisibility((~i9) & decorView.getSystemUiVisibility());
        }

        d(android.view.WindowInsetsController windowInsetsController, W.V0 v02, W.M m9) {
            this.f5202d = new y.i();
            this.f5200b = windowInsetsController;
            this.f5199a = v02;
            this.f5201c = m9;
        }
    }

    public V0(android.view.Window window, android.view.View view) {
        W.M m9 = new W.M(view);
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 35) {
            this.f5196a = new W.V0.f(window, this, m9);
            return;
        }
        if (i9 >= 30) {
            this.f5196a = new W.V0.d(window, this, m9);
            return;
        }
        if (i9 >= 26) {
            this.f5196a = new W.V0.c(window, m9);
        } else if (i9 >= 23) {
            this.f5196a = new W.V0.b(window, m9);
        } else {
            this.f5196a = new W.V0.a(window, m9);
        }
    }

    private static class g {
        g() {
        }

        abstract void a(int i9);

        abstract void d(int i9);

        public void b(boolean z9) {
        }

        public void c(boolean z9) {
        }
    }
}
