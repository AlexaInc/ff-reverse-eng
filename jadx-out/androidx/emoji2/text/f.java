package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f {

    /* renamed from: o, reason: collision with root package name */
    private static final java.lang.Object f9717o = new java.lang.Object();

    /* renamed from: p, reason: collision with root package name */
    private static final java.lang.Object f9718p = new java.lang.Object();

    /* renamed from: q, reason: collision with root package name */
    private static volatile androidx.emoji2.text.f f9719q;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Set f9721b;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.emoji2.text.f.b f9724e;

    /* renamed from: f, reason: collision with root package name */
    final androidx.emoji2.text.f.h f9725f;

    /* renamed from: g, reason: collision with root package name */
    private final androidx.emoji2.text.f.j f9726g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f9727h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f9728i;

    /* renamed from: j, reason: collision with root package name */
    final int[] f9729j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f9730k;

    /* renamed from: l, reason: collision with root package name */
    private final int f9731l;

    /* renamed from: m, reason: collision with root package name */
    private final int f9732m;

    /* renamed from: n, reason: collision with root package name */
    private final androidx.emoji2.text.f.e f9733n;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.locks.ReadWriteLock f9720a = new java.util.concurrent.locks.ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private volatile int f9722c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final android.os.Handler f9723d = new android.os.Handler(android.os.Looper.getMainLooper());

    private static final class a extends androidx.emoji2.text.f.b {

        /* renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f9734b;

        /* renamed from: c, reason: collision with root package name */
        private volatile androidx.emoji2.text.n f9735c;

        /* renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        class C0166a extends androidx.emoji2.text.f.i {
            C0166a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(java.lang.Throwable th) {
                androidx.emoji2.text.f.a.this.f9737a.n(th);
            }

            @Override // androidx.emoji2.text.f.i
            public void b(androidx.emoji2.text.n nVar) {
                androidx.emoji2.text.f.a.this.d(nVar);
            }
        }

        a(androidx.emoji2.text.f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.f9737a.f9725f.a(new androidx.emoji2.text.f.a.C0166a());
            } catch (java.lang.Throwable th) {
                this.f9737a.n(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        java.lang.CharSequence b(java.lang.CharSequence charSequence, int i9, int i10, int i11, boolean z9) {
            return this.f9734b.h(charSequence, i9, i10, i11, z9);
        }

        @Override // androidx.emoji2.text.f.b
        void c(android.view.inputmethod.EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f9735c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f9737a.f9727h);
        }

        void d(androidx.emoji2.text.n nVar) {
            if (nVar == null) {
                this.f9737a.n(new java.lang.IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f9735c = nVar;
            androidx.emoji2.text.n nVar2 = this.f9735c;
            androidx.emoji2.text.f.j jVar = this.f9737a.f9726g;
            androidx.emoji2.text.f.e eVar = this.f9737a.f9733n;
            androidx.emoji2.text.f fVar = this.f9737a;
            this.f9734b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f9728i, fVar.f9729j, androidx.emoji2.text.h.a());
            this.f9737a.o();
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final androidx.emoji2.text.f f9737a;

        b(androidx.emoji2.text.f fVar) {
            this.f9737a = fVar;
        }

        abstract void a();

        abstract java.lang.CharSequence b(java.lang.CharSequence charSequence, int i9, int i10, int i11, boolean z9);

        abstract void c(android.view.inputmethod.EditorInfo editorInfo);
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final androidx.emoji2.text.f.h f9738a;

        /* renamed from: b, reason: collision with root package name */
        androidx.emoji2.text.f.j f9739b;

        /* renamed from: c, reason: collision with root package name */
        boolean f9740c;

        /* renamed from: d, reason: collision with root package name */
        boolean f9741d;

        /* renamed from: e, reason: collision with root package name */
        int[] f9742e;

        /* renamed from: f, reason: collision with root package name */
        java.util.Set f9743f;

        /* renamed from: g, reason: collision with root package name */
        boolean f9744g;

        /* renamed from: h, reason: collision with root package name */
        int f9745h = -16711936;

        /* renamed from: i, reason: collision with root package name */
        int f9746i = 0;

        /* renamed from: j, reason: collision with root package name */
        androidx.emoji2.text.f.e f9747j = new androidx.emoji2.text.e();

        protected c(androidx.emoji2.text.f.h hVar) {
            V.g.h(hVar, "metadataLoader cannot be null.");
            this.f9738a = hVar;
        }

        protected final androidx.emoji2.text.f.h a() {
            return this.f9738a;
        }

        public androidx.emoji2.text.f.c b(int i9) {
            this.f9746i = i9;
            return this;
        }
    }

    public static class d implements androidx.emoji2.text.f.j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(androidx.emoji2.text.p pVar) {
            return new androidx.emoji2.text.q(pVar);
        }
    }

    public interface e {
        boolean a(java.lang.CharSequence charSequence, int i9, int i10, int i11);
    }

    /* renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    public static abstract class AbstractC0167f {
        public void a(java.lang.Throwable th) {
        }

        public void b() {
        }
    }

    private static class g implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.List f9748a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Throwable f9749b;

        /* renamed from: c, reason: collision with root package name */
        private final int f9750c;

        g(androidx.emoji2.text.f.AbstractC0167f abstractC0167f, int i9) {
            this(java.util.Arrays.asList((androidx.emoji2.text.f.AbstractC0167f) V.g.h(abstractC0167f, "initCallback cannot be null")), i9, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f9748a.size();
            int i9 = 0;
            if (this.f9750c != 1) {
                while (i9 < size) {
                    ((androidx.emoji2.text.f.AbstractC0167f) this.f9748a.get(i9)).a(this.f9749b);
                    i9++;
                }
            } else {
                while (i9 < size) {
                    ((androidx.emoji2.text.f.AbstractC0167f) this.f9748a.get(i9)).b();
                    i9++;
                }
            }
        }

        g(java.util.Collection collection, int i9) {
            this(collection, i9, null);
        }

        g(java.util.Collection collection, int i9, java.lang.Throwable th) {
            V.g.h(collection, "initCallbacks cannot be null");
            this.f9748a = new java.util.ArrayList(collection);
            this.f9750c = i9;
            this.f9749b = th;
        }
    }

    public interface h {
        void a(androidx.emoji2.text.f.i iVar);
    }

    public static abstract class i {
        public abstract void a(java.lang.Throwable th);

        public abstract void b(androidx.emoji2.text.n nVar);
    }

    public interface j {
        androidx.emoji2.text.j a(androidx.emoji2.text.p pVar);
    }

    private f(androidx.emoji2.text.f.c cVar) {
        this.f9727h = cVar.f9740c;
        this.f9728i = cVar.f9741d;
        this.f9729j = cVar.f9742e;
        this.f9730k = cVar.f9744g;
        this.f9731l = cVar.f9745h;
        this.f9725f = cVar.f9738a;
        this.f9732m = cVar.f9746i;
        this.f9733n = cVar.f9747j;
        y.b bVar = new y.b();
        this.f9721b = bVar;
        androidx.emoji2.text.f.j jVar = cVar.f9739b;
        this.f9726g = jVar == null ? new androidx.emoji2.text.f.d() : jVar;
        java.util.Set set = cVar.f9743f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f9743f);
        }
        this.f9724e = new androidx.emoji2.text.f.a(this);
        m();
    }

    public static androidx.emoji2.text.f c() {
        androidx.emoji2.text.f fVar;
        synchronized (f9717o) {
            fVar = f9719q;
            V.g.i(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean f(android.view.inputmethod.InputConnection inputConnection, android.text.Editable editable, int i9, int i10, boolean z9) {
        return androidx.emoji2.text.i.b(inputConnection, editable, i9, i10, z9);
    }

    public static boolean g(android.text.Editable editable, int i9, android.view.KeyEvent keyEvent) {
        return androidx.emoji2.text.i.c(editable, i9, keyEvent);
    }

    public static androidx.emoji2.text.f h(androidx.emoji2.text.f.c cVar) {
        androidx.emoji2.text.f fVar;
        androidx.emoji2.text.f fVar2 = f9719q;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f9717o) {
            try {
                fVar = f9719q;
                if (fVar == null) {
                    fVar = new androidx.emoji2.text.f(cVar);
                    f9719q = fVar;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean i() {
        return f9719q != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.f9720a.writeLock().lock();
        try {
            if (this.f9732m == 0) {
                this.f9722c = 0;
            }
            this.f9720a.writeLock().unlock();
            if (e() == 0) {
                this.f9724e.a();
            }
        } catch (java.lang.Throwable th) {
            this.f9720a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f9731l;
    }

    public int e() {
        this.f9720a.readLock().lock();
        try {
            return this.f9722c;
        } finally {
            this.f9720a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f9730k;
    }

    public void l() {
        V.g.i(this.f9732m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f9720a.writeLock().lock();
        try {
            if (this.f9722c == 0) {
                return;
            }
            this.f9722c = 0;
            this.f9720a.writeLock().unlock();
            this.f9724e.a();
        } finally {
            this.f9720a.writeLock().unlock();
        }
    }

    void n(java.lang.Throwable th) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f9720a.writeLock().lock();
        try {
            this.f9722c = 2;
            arrayList.addAll(this.f9721b);
            this.f9721b.clear();
            this.f9720a.writeLock().unlock();
            this.f9723d.post(new androidx.emoji2.text.f.g(arrayList, this.f9722c, th));
        } catch (java.lang.Throwable th2) {
            this.f9720a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f9720a.writeLock().lock();
        try {
            this.f9722c = 1;
            arrayList.addAll(this.f9721b);
            this.f9721b.clear();
            this.f9720a.writeLock().unlock();
            this.f9723d.post(new androidx.emoji2.text.f.g(arrayList, this.f9722c));
        } catch (java.lang.Throwable th) {
            this.f9720a.writeLock().unlock();
            throw th;
        }
    }

    public java.lang.CharSequence p(java.lang.CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public java.lang.CharSequence q(java.lang.CharSequence charSequence, int i9, int i10) {
        return r(charSequence, i9, i10, com.google.protobuf.Reader.READ_DONE);
    }

    public java.lang.CharSequence r(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
        return s(charSequence, i9, i10, i11, 0);
    }

    public java.lang.CharSequence s(java.lang.CharSequence charSequence, int i9, int i10, int i11, int i12) {
        V.g.i(k(), "Not initialized yet");
        V.g.e(i9, "start cannot be negative");
        V.g.e(i10, "end cannot be negative");
        V.g.e(i11, "maxEmojiCount cannot be negative");
        V.g.b(i9 <= i10, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        V.g.b(i9 <= charSequence.length(), "start should be < than charSequence length");
        V.g.b(i10 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i9 == i10) {
            return charSequence;
        }
        return this.f9724e.b(charSequence, i9, i10, i11, i12 != 1 ? i12 != 2 ? this.f9727h : false : true);
    }

    public void t(androidx.emoji2.text.f.AbstractC0167f abstractC0167f) {
        V.g.h(abstractC0167f, "initCallback cannot be null");
        this.f9720a.writeLock().lock();
        try {
            if (this.f9722c != 1 && this.f9722c != 2) {
                this.f9721b.add(abstractC0167f);
                this.f9720a.writeLock().unlock();
            }
            this.f9723d.post(new androidx.emoji2.text.f.g(abstractC0167f, this.f9722c));
            this.f9720a.writeLock().unlock();
        } catch (java.lang.Throwable th) {
            this.f9720a.writeLock().unlock();
            throw th;
        }
    }

    public void u(androidx.emoji2.text.f.AbstractC0167f abstractC0167f) {
        V.g.h(abstractC0167f, "initCallback cannot be null");
        this.f9720a.writeLock().lock();
        try {
            this.f9721b.remove(abstractC0167f);
        } finally {
            this.f9720a.writeLock().unlock();
        }
    }

    public void v(android.view.inputmethod.EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new android.os.Bundle();
        }
        this.f9724e.c(editorInfo);
    }
}
