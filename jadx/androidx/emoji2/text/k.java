package androidx.emoji2.text;

import R.u;
import S.l;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.emoji2.text.f;
import androidx.emoji2.text.k;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class k extends f.c {

    /* renamed from: k, reason: collision with root package name */
    private static final a f6809k = new a();

    public static class a {
        public Typeface a(Context context, l.b bVar) {
            return S.l.a(context, null, new l.b[]{bVar});
        }

        public l.a b(Context context, S.j jVar) {
            return S.l.b(context, null, jVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements f.h {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6810a;

        /* renamed from: b, reason: collision with root package name */
        private final S.j f6811b;

        /* renamed from: c, reason: collision with root package name */
        private final a f6812c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f6813d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private Handler f6814e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f6815f;

        /* renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f6816g;

        /* renamed from: h, reason: collision with root package name */
        f.i f6817h;

        /* renamed from: i, reason: collision with root package name */
        private ContentObserver f6818i;

        /* renamed from: j, reason: collision with root package name */
        private Runnable f6819j;

        b(Context context, S.j jVar, a aVar) {
            V.g.h(context, "Context cannot be null");
            V.g.h(jVar, "FontRequest cannot be null");
            this.f6810a = context.getApplicationContext();
            this.f6811b = jVar;
            this.f6812c = aVar;
        }

        private void b() {
            synchronized (this.f6813d) {
                try {
                    this.f6817h = null;
                    ContentObserver contentObserver = this.f6818i;
                    if (contentObserver != null) {
                        this.f6812c.c(this.f6810a, contentObserver);
                        this.f6818i = null;
                    }
                    Handler handler = this.f6814e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f6819j);
                    }
                    this.f6814e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f6816g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f6815f = null;
                    this.f6816g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private l.b e() {
            try {
                l.a b5 = this.f6812c.b(this.f6810a, this.f6811b);
                if (b5.e() == 0) {
                    l.b[] c5 = b5.c();
                    if (c5 == null || c5.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return c5[0];
                }
                throw new RuntimeException("fetchFonts failed (" + b5.e() + ")");
            } catch (PackageManager.NameNotFoundException e5) {
                throw new RuntimeException("provider not found", e5);
            }
        }

        @Override // androidx.emoji2.text.f.h
        public void a(f.i iVar) {
            V.g.h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f6813d) {
                this.f6817h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f6813d) {
                try {
                    if (this.f6817h == null) {
                        return;
                    }
                    try {
                        l.b e5 = e();
                        int b5 = e5.b();
                        if (b5 == 2) {
                            synchronized (this.f6813d) {
                            }
                        }
                        if (b5 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + b5 + ")");
                        }
                        try {
                            u.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface a5 = this.f6812c.a(this.f6810a, e5);
                            ByteBuffer f5 = M.o.f(this.f6810a, null, e5.d());
                            if (f5 == null || a5 == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n b6 = n.b(a5, f5);
                            u.b();
                            synchronized (this.f6813d) {
                                try {
                                    f.i iVar = this.f6817h;
                                    if (iVar != null) {
                                        iVar.b(b6);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (Throwable th) {
                            u.b();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (this.f6813d) {
                            try {
                                f.i iVar2 = this.f6817h;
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
            synchronized (this.f6813d) {
                try {
                    if (this.f6817h == null) {
                        return;
                    }
                    if (this.f6815f == null) {
                        ThreadPoolExecutor b5 = c.b("emojiCompat");
                        this.f6816g = b5;
                        this.f6815f = b5;
                    }
                    this.f6815f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            k.b.this.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f6813d) {
                this.f6815f = executor;
            }
        }
    }

    public k(Context context, S.j jVar) {
        super(new b(context, jVar, f6809k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
