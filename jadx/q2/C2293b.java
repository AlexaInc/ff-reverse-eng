package q2;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import p2.C2271c;
import p2.C2279k;

/* renamed from: q2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2293b {

    /* renamed from: a, reason: collision with root package name */
    public static final C2293b f22872a = new C2293b();

    /* renamed from: b, reason: collision with root package name */
    private static final int f22873b = Process.myUid();

    /* renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f22874c = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: d, reason: collision with root package name */
    private static String f22875d = "";

    /* renamed from: e, reason: collision with root package name */
    private static final Runnable f22876e = new Runnable() { // from class: q2.a
        @Override // java.lang.Runnable
        public final void run() {
            C2293b.b();
        }
    };

    private C2293b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b() {
        try {
            Object systemService = com.facebook.e.l().getSystemService("activity");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            c((ActivityManager) systemService);
        } catch (Exception unused) {
        }
    }

    public static final void c(ActivityManager activityManager) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        if (activityManager == null || (processesInErrorState = activityManager.getProcessesInErrorState()) == null) {
            return;
        }
        for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
            if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == f22873b) {
                Thread thread = Looper.getMainLooper().getThread();
                Intrinsics.checkNotNullExpressionValue(thread, "getThread(...)");
                String g5 = C2279k.g(thread);
                if (!Intrinsics.a(g5, f22875d) && C2279k.k(thread)) {
                    f22875d = g5;
                    C2271c.a.a(processErrorStateInfo.shortMsg, g5).g();
                }
            }
        }
    }

    public static final void d() {
        f22874c.scheduleWithFixedDelay(f22876e, 0L, 500L, TimeUnit.MILLISECONDS);
    }
}
