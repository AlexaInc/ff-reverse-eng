package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f {

    /* renamed from: o, reason: collision with root package name */
    private static final Object f6751o = new Object();

    /* renamed from: p, reason: collision with root package name */
    private static final Object f6752p = new Object();

    /* renamed from: q, reason: collision with root package name */
    private static volatile f f6753q;

    /* renamed from: b, reason: collision with root package name */
    private final Set f6755b;

    /* renamed from: e, reason: collision with root package name */
    private final b f6758e;

    /* renamed from: f, reason: collision with root package name */
    final h f6759f;

    /* renamed from: g, reason: collision with root package name */
    private final j f6760g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f6761h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f6762i;

    /* renamed from: j, reason: collision with root package name */
    final int[] f6763j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f6764k;

    /* renamed from: l, reason: collision with root package name */
    private final int f6765l;

    /* renamed from: m, reason: collision with root package name */
    private final int f6766m;

    /* renamed from: n, reason: collision with root package name */
    private final e f6767n;

    /* renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f6754a = new ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private volatile int f6756c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f6757d = new Handler(Looper.getMainLooper());

    private static final class a extends b {

        /* renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f6768b;

        /* renamed from: c, reason: collision with root package name */
        private volatile n f6769c;

        /* renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        class C0102a extends i {
            C0102a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                a.this.f6771a.n(th);
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                a.this.d(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.f6771a.f6759f.a(new C0102a());
            } catch (Throwable th) {
                this.f6771a.n(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i5, int i6, int i7, boolean z5) {
            return this.f6768b.h(charSequence, i5, i6, i7, z5);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f6769c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f6771a.f6761h);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.f6771a.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f6769c = nVar;
            n nVar2 = this.f6769c;
            j jVar = this.f6771a.f6760g;
            e eVar = this.f6771a.f6767n;
            f fVar = this.f6771a;
            this.f6768b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f6762i, fVar.f6763j, androidx.emoji2.text.h.a());
            this.f6771a.o();
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final f f6771a;

        b(f fVar) {
            this.f6771a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i5, int i6, int i7, boolean z5);

        abstract void c(EditorInfo editorInfo);
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final h f6772a;

        /* renamed from: b, reason: collision with root package name */
        j f6773b;

        /* renamed from: c, reason: collision with root package name */
        boolean f6774c;

        /* renamed from: d, reason: collision with root package name */
        boolean f6775d;

        /* renamed from: e, reason: collision with root package name */
        int[] f6776e;

        /* renamed from: f, reason: collision with root package name */
        Set f6777f;

        /* renamed from: g, reason: collision with root package name */
        boolean f6778g;

        /* renamed from: h, reason: collision with root package name */
        int f6779h = -16711936;

        /* renamed from: i, reason: collision with root package name */
        int f6780i = 0;

        /* renamed from: j, reason: collision with root package name */
        e f6781j = new androidx.emoji2.text.e();

        protected c(h hVar) {
            V.g.h(hVar, "metadataLoader cannot be null.");
            this.f6772a = hVar;
        }

        protected final h a() {
            return this.f6772a;
        }

        public c b(int i5) {
            this.f6780i = i5;
            return this;
        }
    }

    public static class d implements j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(p pVar) {
            return new q(pVar);
        }
    }

    public interface e {
        boolean a(CharSequence charSequence, int i5, int i6, int i7);
    }

    /* renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    public static abstract class AbstractC0103f {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    private static class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final List f6782a;

        /* renamed from: b, reason: collision with root package name */
        private final Throwable f6783b;

        /* renamed from: c, reason: collision with root package name */
        private final int f6784c;

        g(AbstractC0103f abstractC0103f, int i5) {
            this(Arrays.asList((AbstractC0103f) V.g.h(abstractC0103f, "initCallback cannot be null")), i5, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f6782a.size();
            int i5 = 0;
            if (this.f6784c != 1) {
                while (i5 < size) {
                    ((AbstractC0103f) this.f6782a.get(i5)).a(this.f6783b);
                    i5++;
                }
            } else {
                while (i5 < size) {
                    ((AbstractC0103f) this.f6782a.get(i5)).b();
                    i5++;
                }
            }
        }

        g(Collection collection, int i5) {
            this(collection, i5, null);
        }

        g(Collection collection, int i5, Throwable th) {
            V.g.h(collection, "initCallbacks cannot be null");
            this.f6782a = new ArrayList(collection);
            this.f6784c = i5;
            this.f6783b = th;
        }
    }

    public interface h {
        void a(i iVar);
    }

    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    public interface j {
        androidx.emoji2.text.j a(p pVar);
    }

    private f(c cVar) {
        this.f6761h = cVar.f6774c;
        this.f6762i = cVar.f6775d;
        this.f6763j = cVar.f6776e;
        this.f6764k = cVar.f6778g;
        this.f6765l = cVar.f6779h;
        this.f6759f = cVar.f6772a;
        this.f6766m = cVar.f6780i;
        this.f6767n = cVar.f6781j;
        y.b bVar = new y.b();
        this.f6755b = bVar;
        j jVar = cVar.f6773b;
        this.f6760g = jVar == null ? new d() : jVar;
        Set set = cVar.f6777f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f6777f);
        }
        this.f6758e = new a(this);
        m();
    }

    public static f c() {
        f fVar;
        synchronized (f6751o) {
            fVar = f6753q;
            V.g.i(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean f(InputConnection inputConnection, Editable editable, int i5, int i6, boolean z5) {
        return androidx.emoji2.text.i.b(inputConnection, editable, i5, i6, z5);
    }

    public static boolean g(Editable editable, int i5, KeyEvent keyEvent) {
        return androidx.emoji2.text.i.c(editable, i5, keyEvent);
    }

    public static f h(c cVar) {
        f fVar;
        f fVar2 = f6753q;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f6751o) {
            try {
                fVar = f6753q;
                if (fVar == null) {
                    fVar = new f(cVar);
                    f6753q = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean i() {
        return f6753q != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.f6754a.writeLock().lock();
        try {
            if (this.f6766m == 0) {
                this.f6756c = 0;
            }
            this.f6754a.writeLock().unlock();
            if (e() == 0) {
                this.f6758e.a();
            }
        } catch (Throwable th) {
            this.f6754a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f6765l;
    }

    public int e() {
        this.f6754a.readLock().lock();
        try {
            return this.f6756c;
        } finally {
            this.f6754a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f6764k;
    }

    public void l() {
        V.g.i(this.f6766m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f6754a.writeLock().lock();
        try {
            if (this.f6756c == 0) {
                return;
            }
            this.f6756c = 0;
            this.f6754a.writeLock().unlock();
            this.f6758e.a();
        } finally {
            this.f6754a.writeLock().unlock();
        }
    }

    void n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f6754a.writeLock().lock();
        try {
            this.f6756c = 2;
            arrayList.addAll(this.f6755b);
            this.f6755b.clear();
            this.f6754a.writeLock().unlock();
            this.f6757d.post(new g(arrayList, this.f6756c, th));
        } catch (Throwable th2) {
            this.f6754a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        ArrayList arrayList = new ArrayList();
        this.f6754a.writeLock().lock();
        try {
            this.f6756c = 1;
            arrayList.addAll(this.f6755b);
            this.f6755b.clear();
            this.f6754a.writeLock().unlock();
            this.f6757d.post(new g(arrayList, this.f6756c));
        } catch (Throwable th) {
            this.f6754a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence p(CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence q(CharSequence charSequence, int i5, int i6) {
        return r(charSequence, i5, i6, Integer.MAX_VALUE);
    }

    public CharSequence r(CharSequence charSequence, int i5, int i6, int i7) {
        return s(charSequence, i5, i6, i7, 0);
    }

    public CharSequence s(CharSequence charSequence, int i5, int i6, int i7, int i8) {
        V.g.i(k(), "Not initialized yet");
        V.g.e(i5, "start cannot be negative");
        V.g.e(i6, "end cannot be negative");
        V.g.e(i7, "maxEmojiCount cannot be negative");
        V.g.b(i5 <= i6, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        V.g.b(i5 <= charSequence.length(), "start should be < than charSequence length");
        V.g.b(i6 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i5 == i6) {
            return charSequence;
        }
        return this.f6758e.b(charSequence, i5, i6, i7, i8 != 1 ? i8 != 2 ? this.f6761h : false : true);
    }

    public void t(AbstractC0103f abstractC0103f) {
        V.g.h(abstractC0103f, "initCallback cannot be null");
        this.f6754a.writeLock().lock();
        try {
            if (this.f6756c != 1 && this.f6756c != 2) {
                this.f6755b.add(abstractC0103f);
                this.f6754a.writeLock().unlock();
            }
            this.f6757d.post(new g(abstractC0103f, this.f6756c));
            this.f6754a.writeLock().unlock();
        } catch (Throwable th) {
            this.f6754a.writeLock().unlock();
            throw th;
        }
    }

    public void u(AbstractC0103f abstractC0103f) {
        V.g.h(abstractC0103f, "initCallback cannot be null");
        this.f6754a.writeLock().lock();
        try {
            this.f6755b.remove(abstractC0103f);
        } finally {
            this.f6754a.writeLock().unlock();
        }
    }

    public void v(EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f6758e.c(editorInfo);
    }
}
