package com.beetalk.sdk.plugin;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.plugin.impl.fb.h;
import com.beetalk.sdk.plugin.impl.fb.i;
import com.beetalk.sdk.plugin.impl.fb.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import u1.C2412a;
import u1.C2413b;
import u1.C2414c;
import v1.C2424b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: g, reason: collision with root package name */
    private static volatile c f10469g;

    /* renamed from: a, reason: collision with root package name */
    private final Handler f10470a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f10471b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f10472c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final HashMap f10473d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f10474e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f10475f = new HashMap();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10476a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.beetalk.sdk.plugin.b f10477b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f10478c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Activity f10479d;

        a(String str, com.beetalk.sdk.plugin.b bVar, Object obj, Activity activity) {
            this.f10476a = str;
            this.f10477b = bVar;
            this.f10478c = obj;
            this.f10479d = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0713k.i("invokePlugin: %s", this.f10476a);
            c.this.f10472c.put(this.f10476a, this.f10477b);
            c.this.f10475f.put(this.f10476a, this.f10478c);
            com.beetalk.sdk.plugin.a l5 = c.this.l(this.f10476a);
            if (!l5.a()) {
                c.this.p(l5, this.f10479d);
            } else if ("vk.share".equals(this.f10476a)) {
                GGPluginActivityCompat.A0(this.f10479d, this.f10476a, l5.e().intValue());
            } else {
                GGPluginActivity.b(this.f10479d, this.f10476a, l5.e().intValue());
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10481a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f10482b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f10483c;

        b(String str, Activity activity, Object obj) {
            this.f10481a = str;
            this.f10482b = activity;
            this.f10483c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.beetalk.sdk.plugin.a) c.this.f10471b.get(this.f10481a)).a()) {
                this.f10482b.finish();
            }
            boolean j5 = c.this.j(this.f10481a, this.f10483c);
            boolean i5 = c.this.i(this.f10481a, this.f10483c);
            if (j5 || i5) {
                c.this.f10474e.remove(this.f10481a);
            } else {
                c.this.f10474e.put(this.f10481a, this.f10483c);
            }
        }
    }

    /* renamed from: com.beetalk.sdk.plugin.c$c, reason: collision with other inner class name */
    class RunnableC0157c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.beetalk.sdk.plugin.a f10485a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f10486b;

        RunnableC0157c(com.beetalk.sdk.plugin.a aVar, Activity activity) {
            this.f10485a = aVar;
            this.f10486b = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10485a.b(this.f10486b, c.this.f10475f.remove(this.f10485a.d()));
        }
    }

    private c() {
        m();
        this.f10470a = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i(String str, Object obj) {
        List list = (List) this.f10473d.get(str);
        if (list == null || list.size() <= 0) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.beetalk.sdk.plugin.b) it.next()).onPluginResult(obj);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(String str, Object obj) {
        com.beetalk.sdk.plugin.b bVar = (com.beetalk.sdk.plugin.b) this.f10472c.remove(str);
        if (bVar == null) {
            return false;
        }
        bVar.onPluginResult(obj);
        return true;
    }

    public static c k() {
        if (f10469g == null) {
            synchronized (c.class) {
                try {
                    if (f10469g == null) {
                        f10469g = new c();
                    }
                } finally {
                }
            }
        }
        return f10469g;
    }

    private void m() {
        h(new C2424b());
        h(new com.beetalk.sdk.plugin.impl.friends.b());
        h(new com.beetalk.sdk.plugin.impl.friends.e());
        h(new com.beetalk.sdk.plugin.impl.friends.d());
        h(new C2413b());
        h(new C2412a());
        h(new C2414c());
        h(new h());
        h(new j());
        h(new com.beetalk.sdk.plugin.impl.fb.d());
        h(new com.beetalk.sdk.plugin.impl.fb.e());
        h(new com.beetalk.sdk.plugin.impl.misc.c());
        h(new com.beetalk.sdk.plugin.impl.fb.b());
        h(new com.beetalk.sdk.plugin.impl.fb.c());
        h(new com.beetalk.sdk.plugin.impl.fb.g());
        h(new com.beetalk.sdk.plugin.impl.fb.f());
        h(new i());
        h(new com.beetalk.sdk.plugin.impl.vk.c());
        h(new com.beetalk.sdk.plugin.impl.line.a());
        h(new com.beetalk.sdk.plugin.impl.tiktok.f());
    }

    private void q(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            this.f10470a.post(runnable);
        }
    }

    public void h(com.beetalk.sdk.plugin.a aVar) {
        if (!this.f10471b.containsKey(aVar.d())) {
            this.f10471b.put(aVar.d(), aVar);
            return;
        }
        throw new ExceptionInInitializerError("Plugin Already exists for Key: " + aVar.d());
    }

    public com.beetalk.sdk.plugin.a l(String str) {
        return (com.beetalk.sdk.plugin.a) this.f10471b.get(str);
    }

    public void n(Activity activity, String str, Object obj, com.beetalk.sdk.plugin.b bVar) {
        q(new a(str, bVar, obj, activity));
    }

    public void o(Object obj, Activity activity, String str) {
        q(new b(str, activity, obj));
    }

    void p(com.beetalk.sdk.plugin.a aVar, Activity activity) {
        q(new RunnableC0157c(aVar, activity));
    }
}
