package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.f;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    static c f4341a = new c(new d());

    /* renamed from: b, reason: collision with root package name */
    private static int f4342b = -100;

    /* renamed from: c, reason: collision with root package name */
    private static R.i f4343c = null;

    /* renamed from: d, reason: collision with root package name */
    private static R.i f4344d = null;

    /* renamed from: e, reason: collision with root package name */
    private static Boolean f4345e = null;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f4346f = false;

    /* renamed from: g, reason: collision with root package name */
    private static final y.b f4347g = new y.b();

    /* renamed from: h, reason: collision with root package name */
    private static final Object f4348h = new Object();

    /* renamed from: i, reason: collision with root package name */
    private static final Object f4349i = new Object();

    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    static class c implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Object f4350a = new Object();

        /* renamed from: b, reason: collision with root package name */
        final Queue f4351b = new ArrayDeque();

        /* renamed from: c, reason: collision with root package name */
        final Executor f4352c;

        /* renamed from: d, reason: collision with root package name */
        Runnable f4353d;

        c(Executor executor) {
            this.f4352c = executor;
        }

        public static /* synthetic */ void a(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.b();
            }
        }

        protected void b() {
            synchronized (this.f4350a) {
                try {
                    Runnable runnable = (Runnable) this.f4351b.poll();
                    this.f4353d = runnable;
                    if (runnable != null) {
                        this.f4352c.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f4350a) {
                try {
                    this.f4351b.add(new Runnable() { // from class: androidx.appcompat.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.c.a(f.c.this, runnable);
                        }
                    });
                    if (this.f4353d == null) {
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    f() {
    }

    static void D(f fVar) {
        synchronized (f4348h) {
            E(fVar);
        }
    }

    private static void E(f fVar) {
        synchronized (f4348h) {
            try {
                Iterator it = f4347g.iterator();
                while (it.hasNext()) {
                    f fVar2 = (f) ((WeakReference) it.next()).get();
                    if (fVar2 == fVar || fVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void M(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (k().f()) {
                    String b5 = androidx.core.app.e.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(b5));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void N(final Context context) {
        if (u(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f4346f) {
                    return;
                }
                f4341a.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.c(context);
                    }
                });
                return;
            }
            synchronized (f4349i) {
                try {
                    R.i iVar = f4343c;
                    if (iVar == null) {
                        if (f4344d == null) {
                            f4344d = R.i.c(androidx.core.app.e.b(context));
                        }
                        if (f4344d.f()) {
                        } else {
                            f4343c = f4344d;
                        }
                    } else if (!iVar.equals(f4344d)) {
                        R.i iVar2 = f4343c;
                        f4344d = iVar2;
                        androidx.core.app.e.a(context, iVar2.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        M(context);
        f4346f = true;
    }

    static void d(f fVar) {
        synchronized (f4348h) {
            E(fVar);
            f4347g.add(new WeakReference(fVar));
        }
    }

    public static f h(Activity activity, InterfaceC0443d interfaceC0443d) {
        return new AppCompatDelegateImpl(activity, interfaceC0443d);
    }

    public static f i(Dialog dialog, InterfaceC0443d interfaceC0443d) {
        return new AppCompatDelegateImpl(dialog, interfaceC0443d);
    }

    public static R.i k() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object o5 = o();
            if (o5 != null) {
                return R.i.i(b.a(o5));
            }
        } else {
            R.i iVar = f4343c;
            if (iVar != null) {
                return iVar;
            }
        }
        return R.i.e();
    }

    public static int m() {
        return f4342b;
    }

    static Object o() {
        Context l5;
        Iterator it = f4347g.iterator();
        while (it.hasNext()) {
            f fVar = (f) ((WeakReference) it.next()).get();
            if (fVar != null && (l5 = fVar.l()) != null) {
                return l5.getSystemService("locale");
            }
        }
        return null;
    }

    static R.i q() {
        return f4343c;
    }

    static boolean u(Context context) {
        if (f4345e == null) {
            try {
                Bundle bundle = y.a(context).metaData;
                if (bundle != null) {
                    f4345e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f4345e = Boolean.FALSE;
            }
        }
        return f4345e.booleanValue();
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C();

    public abstract boolean F(int i5);

    public abstract void G(int i5);

    public abstract void H(View view);

    public abstract void I(View view, ViewGroup.LayoutParams layoutParams);

    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void K(int i5);

    public abstract void L(CharSequence charSequence);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public void f(Context context) {
    }

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract View j(int i5);

    public abstract Context l();

    public abstract int n();

    public abstract MenuInflater p();

    public abstract AbstractC0440a r();

    public abstract void s();

    public abstract void t();

    public abstract void v(Configuration configuration);

    public abstract void w(Bundle bundle);

    public abstract void x();

    public abstract void y(Bundle bundle);

    public abstract void z();
}
