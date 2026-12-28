package co.datadome.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class u {

    /* renamed from: f, reason: collision with root package name */
    private static Map f9479f = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f9480a;

    /* renamed from: b, reason: collision with root package name */
    private String f9481b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f9482c = "";

    /* renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f9483d = Executors.newScheduledThreadPool(1);

    /* renamed from: e, reason: collision with root package name */
    private ExecutorService f9484e = Executors.newSingleThreadExecutor();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u.this.f9482c.isEmpty() || !u.this.f9482c.equals(u.this.f9481b)) {
                u.this.o();
            }
        }
    }

    u(Context context) {
        this.f9480a = c(context);
        n();
    }

    private SharedPreferences c(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static synchronized u d(Context context, String str) {
        u uVar;
        synchronized (u.class) {
            try {
                if (!f9479f.containsKey(str)) {
                    f9479f.put(str, new u(context));
                }
                uVar = (u) f9479f.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }

    private String j() {
        String str = "";
        try {
            str = (String) this.f9484e.submit(new Callable() { // from class: co.datadome.sdk.s
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String l5;
                    l5 = u.this.l();
                    return l5;
                }
            }).get();
        } catch (InterruptedException e5) {
            e = e5;
            e.printStackTrace();
            r.a("Retrieve cookie from disk: " + str);
            return str;
        } catch (ExecutionException e6) {
            e = e6;
            if (e.getMessage() != null && e.getMessage().contains("java.lang.ClassCastException")) {
                return "";
            }
            e.printStackTrace();
            r.a("Retrieve cookie from disk: " + str);
            return str;
        }
        r.a("Retrieve cookie from disk: " + str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String l() {
        return this.f9480a.getString("PREF_COOKIES", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        try {
            this.f9480a.edit().putString("PREF_COOKIES", this.f9481b).apply();
            r.a("Store cookie on disk: " + this.f9481b);
            this.f9482c = this.f9481b;
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    private void n() {
        this.f9483d.scheduleWithFixedDelay(new a(), 1L, 1L, TimeUnit.MINUTES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.f9481b.isEmpty()) {
            return;
        }
        this.f9484e.execute(new Runnable() { // from class: co.datadome.sdk.t
            @Override // java.lang.Runnable
            public final void run() {
                u.this.m();
            }
        });
    }

    protected void f() {
        this.f9480a.edit().remove("PREF_COOKIES").apply();
        this.f9481b = "";
    }

    public void g(String str) {
        if (DataDomeUtils.isValidCookie(str).booleanValue()) {
            this.f9481b = str;
            r.a("Store cookie: " + this.f9481b);
        }
    }

    public String h() {
        if (DataDomeUtils.isNullOrEmpty(this.f9481b).booleanValue()) {
            this.f9481b = j();
        }
        r.a("Retrieve cookie: " + this.f9481b);
        return this.f9481b;
    }
}
