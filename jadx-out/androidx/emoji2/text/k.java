package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
public class k extends androidx.emoji2.text.f.c {

    /* renamed from: k, reason: collision with root package name */
    private static final androidx.emoji2.text.k.a f9775k = new androidx.emoji2.text.k.a();

    public static class a {
        public android.graphics.Typeface a(android.content.Context context, S.l.b bVar) {
            return S.l.a(context, null, new S.l.b[]{bVar});
        }

        public S.l.a b(android.content.Context context, S.j jVar) {
            return S.l.b(context, null, jVar);
        }

        public void c(android.content.Context context, android.database.ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements androidx.emoji2.text.f.h {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Context f9776a;

        /* renamed from: b, reason: collision with root package name */
        private final S.j f9777b;

        /* renamed from: c, reason: collision with root package name */
        private final androidx.emoji2.text.k.a f9778c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.Object f9779d = new java.lang.Object();

        /* renamed from: e, reason: collision with root package name */
        private android.os.Handler f9780e;

        /* renamed from: f, reason: collision with root package name */
        private java.util.concurrent.Executor f9781f;

        /* renamed from: g, reason: collision with root package name */
        private java.util.concurrent.ThreadPoolExecutor f9782g;

        /* renamed from: h, reason: collision with root package name */
        androidx.emoji2.text.f.i f9783h;

        /* renamed from: i, reason: collision with root package name */
        private android.database.ContentObserver f9784i;

        /* renamed from: j, reason: collision with root package name */
        private java.lang.Runnable f9785j;

        b(android.content.Context context, S.j jVar, androidx.emoji2.text.k.a aVar) {
            V.g.h(context, "Context cannot be null");
            V.g.h(jVar, "FontRequest cannot be null");
            this.f9776a = context.getApplicationContext();
            this.f9777b = jVar;
            this.f9778c = aVar;
        }

        private void b() {
            synchronized (this.f9779d) {
                try {
                    this.f9783h = null;
                    android.database.ContentObserver contentObserver = this.f9784i;
                    if (contentObserver != null) {
                        this.f9778c.c(this.f9776a, contentObserver);
                        this.f9784i = null;
                    }
                    android.os.Handler handler = this.f9780e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f9785j);
                    }
                    this.f9780e = null;
                    java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = this.f9782g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f9781f = null;
                    this.f9782g = null;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        private S.l.b e() {
            try {
                S.l.a b9 = this.f9778c.b(this.f9776a, this.f9777b);
                if (b9.e() == 0) {
                    S.l.b[] c9 = b9.c();
                    if (c9 == null || c9.length == 0) {
                        throw new java.lang.RuntimeException("fetchFonts failed (empty result)");
                    }
                    return c9[0];
                }
                throw new java.lang.RuntimeException("fetchFonts failed (" + b9.e() + ")");
            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                throw new java.lang.RuntimeException("provider not found", e9);
            }
        }

        @Override // androidx.emoji2.text.f.h
        public void a(androidx.emoji2.text.f.i iVar) {
            V.g.h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f9779d) {
                this.f9783h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f9779d) {
                try {
                    if (this.f9783h == null) {
                        return;
                    }
                    try {
                        S.l.b e9 = e();
                        int b9 = e9.b();
                        if (b9 == 2) {
                            synchronized (this.f9779d) {
                            }
                        }
                        if (b9 != 0) {
                            throw new java.lang.RuntimeException("fetchFonts result is not OK. (" + b9 + ")");
                        }
                        try {
                            R.u.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            android.graphics.Typeface a9 = this.f9778c.a(this.f9776a, e9);
                            java.nio.ByteBuffer f9 = M.o.f(this.f9776a, null, e9.d());
                            if (f9 == null || a9 == null) {
                                throw new java.lang.RuntimeException("Unable to open file.");
                            }
                            androidx.emoji2.text.n b10 = androidx.emoji2.text.n.b(a9, f9);
                            R.u.b();
                            synchronized (this.f9779d) {
                                try {
                                    androidx.emoji2.text.f.i iVar = this.f9783h;
                                    if (iVar != null) {
                                        iVar.b(b10);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (java.lang.Throwable th) {
                            R.u.b();
                            throw th;
                        }
                    } catch (java.lang.Throwable th2) {
                        synchronized (this.f9779d) {
                            try {
                                androidx.emoji2.text.f.i iVar2 = this.f9783h;
                                if (iVar2 != null) {
                                    iVar2.a(th2);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        void d() {
            synchronized (this.f9779d) {
                try {
                    if (this.f9783h == null) {
                        return;
                    }
                    if (this.f9781f == null) {
                        java.util.concurrent.ThreadPoolExecutor b9 = androidx.emoji2.text.c.b("emojiCompat");
                        this.f9782g = b9;
                        this.f9781f = b9;
                    }
                    this.f9781f.execute(new java.lang.Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.emoji2.text.k.b.this.c();
                        }
                    });
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        public void f(java.util.concurrent.Executor executor) {
            synchronized (this.f9779d) {
                this.f9781f = executor;
            }
        }
    }

    public k(android.content.Context context, S.j jVar) {
        super(new androidx.emoji2.text.k.b(context, jVar, f9775k));
    }

    public androidx.emoji2.text.k c(java.util.concurrent.Executor executor) {
        ((androidx.emoji2.text.k.b) a()).f(executor);
        return this;
    }
}
