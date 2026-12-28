package androidx.work.impl.utils;

import P0.AbstractC0299u;
import P0.L;
import Q0.J;
import Q0.S;
import R.v;
import T0.s;
import Y0.w;
import Y0.x;
import Z0.A;
import Z0.AbstractC0425h;
import Z0.B;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ForceStopRunnable implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    private static final String f8835e = AbstractC0299u.i("ForceStopRunnable");

    /* renamed from: f, reason: collision with root package name */
    private static final long f8836f = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a, reason: collision with root package name */
    private final Context f8837a;

    /* renamed from: b, reason: collision with root package name */
    private final S f8838b;

    /* renamed from: c, reason: collision with root package name */
    private final A f8839c;

    /* renamed from: d, reason: collision with root package name */
    private int f8840d = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private static final String f8841a = AbstractC0299u.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            AbstractC0299u.e().j(f8841a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, S s5) {
        this.f8837a = context.getApplicationContext();
        this.f8838b = s5;
        this.f8839c = s5.m();
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i5) {
        return PendingIntent.getBroadcast(context, -1, c(context), i5);
    }

    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent d5 = d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long currentTimeMillis = System.currentTimeMillis() + f8836f;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, d5);
        }
    }

    public boolean a() {
        boolean i5 = Build.VERSION.SDK_INT >= 23 ? s.i(this.f8837a, this.f8838b.q()) : false;
        WorkDatabase q5 = this.f8838b.q();
        x K5 = q5.K();
        Y0.s J5 = q5.J();
        q5.e();
        try {
            List<w> m5 = K5.m();
            boolean z5 = (m5 == null || m5.isEmpty()) ? false : true;
            if (z5) {
                for (w wVar : m5) {
                    K5.n(L.ENQUEUED, wVar.f3458a);
                    K5.i(wVar.f3458a, -512);
                    K5.d(wVar.f3458a, -1L);
                }
            }
            J5.b();
            q5.D();
            q5.i();
            return z5 || i5;
        } catch (Throwable th) {
            q5.i();
            throw th;
        }
    }

    public void b() {
        boolean a5 = a();
        if (h()) {
            AbstractC0299u.e().a(f8835e, "Rescheduling Workers.");
            this.f8838b.t();
            this.f8838b.m().e(false);
        } else if (e()) {
            AbstractC0299u.e().a(f8835e, "Application was force-stopped, rescheduling.");
            this.f8838b.t();
            this.f8839c.d(this.f8838b.j().a().a());
        } else if (a5) {
            AbstractC0299u.e().a(f8835e, "Found unfinished work, scheduling it.");
            a.f(this.f8838b.j(), this.f8838b.q(), this.f8838b.o());
        }
    }

    public boolean e() {
        List historicalProcessExitReasons;
        int reason;
        long timestamp;
        try {
            int i5 = Build.VERSION.SDK_INT;
            PendingIntent d5 = d(this.f8837a, i5 >= 31 ? 570425344 : 536870912);
            if (i5 >= 30) {
                if (d5 != null) {
                    d5.cancel();
                }
                historicalProcessExitReasons = ((ActivityManager) this.f8837a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long a5 = this.f8839c.a();
                    for (int i6 = 0; i6 < historicalProcessExitReasons.size(); i6++) {
                        ApplicationExitInfo a6 = AbstractC0425h.a(historicalProcessExitReasons.get(i6));
                        reason = a6.getReason();
                        if (reason == 10) {
                            timestamp = a6.getTimestamp();
                            if (timestamp >= a5) {
                                return true;
                            }
                        }
                    }
                }
            } else if (d5 == null) {
                g(this.f8837a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e5) {
            e = e5;
            AbstractC0299u.e().l(f8835e, "Ignoring exception", e);
            return true;
        } catch (SecurityException e6) {
            e = e6;
            AbstractC0299u.e().l(f8835e, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        androidx.work.a j5 = this.f8838b.j();
        if (TextUtils.isEmpty(j5.c())) {
            AbstractC0299u.e().a(f8835e, "The default process name was not specified.");
            return true;
        }
        boolean b5 = B.b(this.f8837a, j5);
        AbstractC0299u.e().a(f8835e, "Is default app process = " + b5);
        return b5;
    }

    public boolean h() {
        return this.f8838b.m().b();
    }

    public void i(long j5) {
        try {
            Thread.sleep(j5);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i5;
        try {
            if (f()) {
                while (true) {
                    try {
                        J.d(this.f8837a);
                        AbstractC0299u.e().a(f8835e, "Performing cleanup operations.");
                        try {
                            b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e5) {
                            i5 = this.f8840d + 1;
                            this.f8840d = i5;
                            if (i5 >= 3) {
                                String str = v.a(this.f8837a) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                AbstractC0299u e6 = AbstractC0299u.e();
                                String str2 = f8835e;
                                e6.d(str2, str, e5);
                                IllegalStateException illegalStateException = new IllegalStateException(str, e5);
                                V.a e7 = this.f8838b.j().e();
                                if (e7 == null) {
                                    throw illegalStateException;
                                }
                                AbstractC0299u.e().b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                e7.accept(illegalStateException);
                            } else {
                                AbstractC0299u.e().b(f8835e, "Retrying after " + (i5 * 300), e5);
                                i(((long) this.f8840d) * 300);
                            }
                        }
                        AbstractC0299u.e().b(f8835e, "Retrying after " + (i5 * 300), e5);
                        i(((long) this.f8840d) * 300);
                    } catch (SQLiteException e8) {
                        AbstractC0299u.e().c(f8835e, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e8);
                        V.a e9 = this.f8838b.j().e();
                        if (e9 == null) {
                            throw illegalStateException2;
                        }
                        e9.accept(illegalStateException2);
                    }
                }
            }
        } finally {
            this.f8838b.s();
        }
    }
}
