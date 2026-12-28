package v3;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w {

    /* renamed from: e, reason: collision with root package name */
    private static w f23238e;

    /* renamed from: a, reason: collision with root package name */
    private final Context f23239a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f23240b;

    /* renamed from: c, reason: collision with root package name */
    private q f23241c = new q(this, null);

    /* renamed from: d, reason: collision with root package name */
    private int f23242d = 1;

    w(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f23240b = scheduledExecutorService;
        this.f23239a = context.getApplicationContext();
    }

    public static synchronized w b(Context context) {
        w wVar;
        synchronized (w.class) {
            try {
                if (f23238e == null) {
                    e4.e.a();
                    f23238e = new w(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new H3.a("MessengerIpcClient"))));
                }
                wVar = f23238e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wVar;
    }

    private final synchronized int f() {
        int i5;
        i5 = this.f23242d;
        this.f23242d = i5 + 1;
        return i5;
    }

    private final synchronized Task g(t tVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(tVar.toString()));
            }
            if (!this.f23241c.g(tVar)) {
                q qVar = new q(this, null);
                this.f23241c = qVar;
                qVar.g(tVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return tVar.f23235b.a();
    }

    public final Task c(int i5, Bundle bundle) {
        return g(new s(f(), i5, bundle));
    }

    public final Task d(int i5, Bundle bundle) {
        return g(new v(f(), i5, bundle));
    }
}
