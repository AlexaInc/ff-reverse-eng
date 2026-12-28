package com.beetalk.sdk.plugin;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {

    /* renamed from: g, reason: collision with root package name */
    private static volatile com.beetalk.sdk.plugin.c f13552g;

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Handler f13553a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.HashMap f13554b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.HashMap f13555c = new java.util.HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final java.util.HashMap f13556d = new java.util.HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final java.util.HashMap f13557e = new java.util.HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final java.util.HashMap f13558f = new java.util.HashMap();

    class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f13559a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.beetalk.sdk.plugin.b f13560b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f13561c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ android.app.Activity f13562d;

        a(java.lang.String str, com.beetalk.sdk.plugin.b bVar, java.lang.Object obj, android.app.Activity activity) {
            this.f13559a = str;
            this.f13560b = bVar;
            this.f13561c = obj;
            this.f13562d = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.beetalk.sdk.helper.C1073k.i("invokePlugin: %s", this.f13559a);
            com.beetalk.sdk.plugin.c.this.f13555c.put(this.f13559a, this.f13560b);
            com.beetalk.sdk.plugin.c.this.f13558f.put(this.f13559a, this.f13561c);
            com.beetalk.sdk.plugin.a l9 = com.beetalk.sdk.plugin.c.this.l(this.f13559a);
            if (!l9.a()) {
                com.beetalk.sdk.plugin.c.this.p(l9, this.f13562d);
            } else if ("vk.share".equals(this.f13559a)) {
                com.beetalk.sdk.plugin.GGPluginActivityCompat.A0(this.f13562d, this.f13559a, l9.e().intValue());
            } else {
                com.beetalk.sdk.plugin.GGPluginActivity.b(this.f13562d, this.f13559a, l9.e().intValue());
            }
        }
    }

    class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f13564a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.app.Activity f13565b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f13566c;

        b(java.lang.String str, android.app.Activity activity, java.lang.Object obj) {
            this.f13564a = str;
            this.f13565b = activity;
            this.f13566c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.beetalk.sdk.plugin.a) com.beetalk.sdk.plugin.c.this.f13554b.get(this.f13564a)).a()) {
                this.f13565b.finish();
            }
            boolean j9 = com.beetalk.sdk.plugin.c.this.j(this.f13564a, this.f13566c);
            boolean i9 = com.beetalk.sdk.plugin.c.this.i(this.f13564a, this.f13566c);
            if (j9 || i9) {
                com.beetalk.sdk.plugin.c.this.f13557e.remove(this.f13564a);
            } else {
                com.beetalk.sdk.plugin.c.this.f13557e.put(this.f13564a, this.f13566c);
            }
        }
    }

    /* renamed from: com.beetalk.sdk.plugin.c$c, reason: collision with other inner class name */
    class RunnableC0225c implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.beetalk.sdk.plugin.a f13568a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.app.Activity f13569b;

        RunnableC0225c(com.beetalk.sdk.plugin.a aVar, android.app.Activity activity) {
            this.f13568a = aVar;
            this.f13569b = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13568a.b(this.f13569b, com.beetalk.sdk.plugin.c.this.f13558f.remove(this.f13568a.d()));
        }
    }

    private c() {
        m();
        this.f13553a = new android.os.Handler(android.os.Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i(java.lang.String str, java.lang.Object obj) {
        java.util.List list = (java.util.List) this.f13556d.get(str);
        if (list == null || list.size() <= 0) {
            return false;
        }
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.beetalk.sdk.plugin.b) it.next()).onPluginResult(obj);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(java.lang.String str, java.lang.Object obj) {
        com.beetalk.sdk.plugin.b bVar = (com.beetalk.sdk.plugin.b) this.f13555c.remove(str);
        if (bVar == null) {
            return false;
        }
        bVar.onPluginResult(obj);
        return true;
    }

    public static com.beetalk.sdk.plugin.c k() {
        if (f13552g == null) {
            synchronized (com.beetalk.sdk.plugin.c.class) {
                try {
                    if (f13552g == null) {
                        f13552g = new com.beetalk.sdk.plugin.c();
                    }
                } finally {
                }
            }
        }
        return f13552g;
    }

    private void m() {
        h(new v1.C3336b());
        h(new com.beetalk.sdk.plugin.impl.friends.b());
        h(new com.beetalk.sdk.plugin.impl.friends.e());
        h(new com.beetalk.sdk.plugin.impl.friends.d());
        h(new u1.C3319b());
        h(new u1.C3318a());
        h(new u1.C3320c());
        h(new com.beetalk.sdk.plugin.impl.fb.h());
        h(new com.beetalk.sdk.plugin.impl.fb.j());
        h(new com.beetalk.sdk.plugin.impl.fb.d());
        h(new com.beetalk.sdk.plugin.impl.fb.e());
        h(new com.beetalk.sdk.plugin.impl.misc.c());
        h(new com.beetalk.sdk.plugin.impl.fb.b());
        h(new com.beetalk.sdk.plugin.impl.fb.c());
        h(new com.beetalk.sdk.plugin.impl.fb.g());
        h(new com.beetalk.sdk.plugin.impl.fb.f());
        h(new com.beetalk.sdk.plugin.impl.fb.i());
        h(new com.beetalk.sdk.plugin.impl.vk.c());
        h(new com.beetalk.sdk.plugin.impl.line.a());
        h(new com.beetalk.sdk.plugin.impl.tiktok.f());
    }

    private void q(java.lang.Runnable runnable) {
        if (java.lang.Thread.currentThread() == android.os.Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            this.f13553a.post(runnable);
        }
    }

    public void h(com.beetalk.sdk.plugin.a aVar) {
        if (!this.f13554b.containsKey(aVar.d())) {
            this.f13554b.put(aVar.d(), aVar);
            return;
        }
        throw new java.lang.ExceptionInInitializerError("Plugin Already exists for Key: " + aVar.d());
    }

    public com.beetalk.sdk.plugin.a l(java.lang.String str) {
        return (com.beetalk.sdk.plugin.a) this.f13554b.get(str);
    }

    public void n(android.app.Activity activity, java.lang.String str, java.lang.Object obj, com.beetalk.sdk.plugin.b bVar) {
        q(new com.beetalk.sdk.plugin.c.a(str, bVar, obj, activity));
    }

    public void o(java.lang.Object obj, android.app.Activity activity, java.lang.String str) {
        q(new com.beetalk.sdk.plugin.c.b(str, activity, obj));
    }

    void p(com.beetalk.sdk.plugin.a aVar, android.app.Activity activity) {
        q(new com.beetalk.sdk.plugin.c.RunnableC0225c(aVar, activity));
    }
}
