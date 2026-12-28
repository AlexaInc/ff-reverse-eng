package co.datadome.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
class u {

    /* renamed from: f, reason: collision with root package name */
    private static java.util.Map f12562f = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences f12563a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f12564b = "";

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f12565c = "";

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f12566d = java.util.concurrent.Executors.newScheduledThreadPool(1);

    /* renamed from: e, reason: collision with root package name */
    private java.util.concurrent.ExecutorService f12567e = java.util.concurrent.Executors.newSingleThreadExecutor();

    class a implements java.lang.Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (co.datadome.sdk.u.this.f12565c.isEmpty() || !co.datadome.sdk.u.this.f12565c.equals(co.datadome.sdk.u.this.f12564b)) {
                co.datadome.sdk.u.this.o();
            }
        }
    }

    u(android.content.Context context) {
        this.f12563a = c(context);
        n();
    }

    private android.content.SharedPreferences c(android.content.Context context) {
        return android.preference.PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static synchronized co.datadome.sdk.u d(android.content.Context context, java.lang.String str) {
        co.datadome.sdk.u uVar;
        synchronized (co.datadome.sdk.u.class) {
            try {
                if (!f12562f.containsKey(str)) {
                    f12562f.put(str, new co.datadome.sdk.u(context));
                }
                uVar = (co.datadome.sdk.u) f12562f.get(str);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return uVar;
    }

    private java.lang.String j() {
        java.lang.String str = "";
        try {
            str = (java.lang.String) this.f12567e.submit(new java.util.concurrent.Callable() { // from class: co.datadome.sdk.s
                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() {
                    java.lang.String l9;
                    l9 = co.datadome.sdk.u.this.l();
                    return l9;
                }
            }).get();
        } catch (java.lang.InterruptedException e9) {
            e = e9;
            e.printStackTrace();
            co.datadome.sdk.r.a("Retrieve cookie from disk: " + str);
            return str;
        } catch (java.util.concurrent.ExecutionException e10) {
            e = e10;
            if (e.getMessage() != null && e.getMessage().contains("java.lang.ClassCastException")) {
                return "";
            }
            e.printStackTrace();
            co.datadome.sdk.r.a("Retrieve cookie from disk: " + str);
            return str;
        }
        co.datadome.sdk.r.a("Retrieve cookie from disk: " + str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ java.lang.String l() {
        return this.f12563a.getString("PREF_COOKIES", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        try {
            this.f12563a.edit().putString("PREF_COOKIES", this.f12564b).apply();
            co.datadome.sdk.r.a("Store cookie on disk: " + this.f12564b);
            this.f12565c = this.f12564b;
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
    }

    private void n() {
        this.f12566d.scheduleWithFixedDelay(new co.datadome.sdk.u.a(), 1L, 1L, java.util.concurrent.TimeUnit.MINUTES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.f12564b.isEmpty()) {
            return;
        }
        this.f12567e.execute(new java.lang.Runnable() { // from class: co.datadome.sdk.t
            @Override // java.lang.Runnable
            public final void run() {
                co.datadome.sdk.u.this.m();
            }
        });
    }

    protected void f() {
        this.f12563a.edit().remove("PREF_COOKIES").apply();
        this.f12564b = "";
    }

    public void g(java.lang.String str) {
        if (co.datadome.sdk.DataDomeUtils.isValidCookie(str).booleanValue()) {
            this.f12564b = str;
            co.datadome.sdk.r.a("Store cookie: " + this.f12564b);
        }
    }

    public java.lang.String h() {
        if (co.datadome.sdk.DataDomeUtils.isNullOrEmpty(this.f12564b).booleanValue()) {
            this.f12564b = j();
        }
        co.datadome.sdk.r.a("Retrieve cookie: " + this.f12564b);
        return this.f12564b;
    }
}
