package G3;

import I3.e;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.util.o;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import z3.AbstractC2546k;
import z3.I;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static final Object f766b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static volatile a f767c;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f768a = new ConcurrentHashMap();

    private a() {
    }

    public static a b() {
        if (f767c == null) {
            synchronized (f766b) {
                try {
                    if (f767c == null) {
                        f767c = new a();
                    }
                } finally {
                }
            }
        }
        a aVar = f767c;
        AbstractC2546k.l(aVar);
        return aVar;
    }

    private final boolean e(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i5, boolean z5, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((e.a(context).c(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!f(serviceConnection)) {
            return h(context, intent, serviceConnection, i5, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.f768a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean h5 = h(context, intent, serviceConnection, i5, executor);
            if (h5) {
                return h5;
            }
            return false;
        } finally {
            this.f768a.remove(serviceConnection, serviceConnection);
        }
    }

    private static boolean f(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof I);
    }

    private static void g(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    private static final boolean h(Context context, Intent intent, ServiceConnection serviceConnection, int i5, Executor executor) {
        boolean bindService;
        if (executor == null) {
            executor = null;
        }
        if (!o.i() || executor == null) {
            return context.bindService(intent, serviceConnection, i5);
        }
        bindService = context.bindService(intent, i5, executor, serviceConnection);
        return bindService;
    }

    public boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i5) {
        return e(context, context.getClass().getName(), intent, serviceConnection, i5, true, null);
    }

    public void c(Context context, ServiceConnection serviceConnection) {
        if (f(serviceConnection)) {
            ConcurrentHashMap concurrentHashMap = this.f768a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    g(context, (ServiceConnection) concurrentHashMap.get(serviceConnection));
                    return;
                } finally {
                    this.f768a.remove(serviceConnection);
                }
            }
        }
        g(context, serviceConnection);
    }

    public final boolean d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i5, Executor executor) {
        return e(context, str, intent, serviceConnection, 4225, true, executor);
    }
}
