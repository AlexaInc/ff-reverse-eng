package S1;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: S1.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0335d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0335d f2400a = new C0335d();

    /* renamed from: b, reason: collision with root package name */
    private static final String f2401b = C0335d.class.getSimpleName();

    /* renamed from: c, reason: collision with root package name */
    private static final ReentrantReadWriteLock f2402c = new ReentrantReadWriteLock();

    /* renamed from: d, reason: collision with root package name */
    private static String f2403d;

    /* renamed from: e, reason: collision with root package name */
    private static volatile boolean f2404e;

    private C0335d() {
    }

    public static final String c() {
        if (!f2404e) {
            Log.w(f2401b, "initStore should have been called before calling setUserID");
            f2400a.d();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f2402c;
        reentrantReadWriteLock.readLock().lock();
        try {
            String str = f2403d;
            reentrantReadWriteLock.readLock().unlock();
            return str;
        } catch (Throwable th) {
            f2402c.readLock().unlock();
            throw th;
        }
    }

    private final void d() {
        if (f2404e) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f2402c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!f2404e) {
                f2403d = PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f2404e = true;
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            f2402c.writeLock().unlock();
            throw th;
        }
    }

    public static final void e() {
        if (f2404e) {
            return;
        }
        F.f2371b.c().execute(new Runnable() { // from class: S1.c
            @Override // java.lang.Runnable
            public final void run() {
                C0335d.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f() {
        f2400a.d();
    }

    public static final void g(final String str) {
        a2.g.b();
        if (!f2404e) {
            Log.w(f2401b, "initStore should have been called before calling setUserID");
            f2400a.d();
        }
        F.f2371b.c().execute(new Runnable() { // from class: S1.b
            @Override // java.lang.Runnable
            public final void run() {
                C0335d.h(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = f2402c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            f2403d = str;
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l()).edit();
            edit.putString("com.facebook.appevents.AnalyticsUserIDStore.userID", f2403d);
            edit.apply();
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            f2402c.writeLock().unlock();
            throw th;
        }
    }
}
