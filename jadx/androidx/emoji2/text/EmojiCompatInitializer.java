package androidx.emoji2.text;

import R.u;
import android.content.Context;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.emoji2.text.f;
import androidx.lifecycle.AbstractC0508d;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.InterfaceC0509e;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class EmojiCompatInitializer implements J0.a {

    class a implements InterfaceC0509e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0515k f6741a;

        a(AbstractC0515k abstractC0515k) {
            this.f6741a = abstractC0515k;
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public void a(androidx.lifecycle.r rVar) {
            EmojiCompatInitializer.this.e();
            this.f6741a.d(this);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void b(androidx.lifecycle.r rVar) {
            AbstractC0508d.a(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void e(androidx.lifecycle.r rVar) {
            AbstractC0508d.c(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void f(androidx.lifecycle.r rVar) {
            AbstractC0508d.f(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void g(androidx.lifecycle.r rVar) {
            AbstractC0508d.b(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void h(androidx.lifecycle.r rVar) {
            AbstractC0508d.e(this, rVar);
        }
    }

    static class b extends f.c {
        protected b(Context context) {
            super(new c(context));
            b(1);
        }
    }

    static class c implements f.h {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6743a;

        class a extends f.i {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ f.i f6744a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ThreadPoolExecutor f6745b;

            a(f.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f6744a = iVar;
                this.f6745b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                try {
                    this.f6744a.a(th);
                } finally {
                    this.f6745b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                try {
                    this.f6744a.b(nVar);
                } finally {
                    this.f6745b.shutdown();
                }
            }
        }

        c(Context context) {
            this.f6743a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.f.h
        public void a(final f.i iVar) {
            final ThreadPoolExecutor b5 = androidx.emoji2.text.c.b("EmojiCompatInitializer");
            b5.execute(new Runnable() { // from class: androidx.emoji2.text.g
                @Override // java.lang.Runnable
                public final void run() {
                    EmojiCompatInitializer.c.this.c(iVar, b5);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c(f.i iVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                k a5 = androidx.emoji2.text.d.a(this.f6743a);
                if (a5 == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                a5.c(threadPoolExecutor);
                a5.a().a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th) {
                iVar.a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    static class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                u.a("EmojiCompat.EmojiCompatInitializer.run");
                if (f.i()) {
                    f.c().l();
                }
            } finally {
                u.b();
            }
        }
    }

    @Override // J0.a
    public List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // J0.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean b(Context context) {
        f.h(new b(context));
        d(context);
        return Boolean.TRUE;
    }

    void d(Context context) {
        AbstractC0515k lifecycle = ((androidx.lifecycle.r) androidx.startup.a.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new a(lifecycle));
    }

    void e() {
        androidx.emoji2.text.c.c().postDelayed(new d(), 500L);
    }
}
